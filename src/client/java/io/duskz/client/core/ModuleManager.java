package io.duskz.client.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.input.KeyInput;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import org.lwjgl.glfw.GLFW;
import io.duskz.client.gui.ClickGuiScreen;
import io.duskz.client.module.misc.ClickGuiModule;
import io.duskz.client.util.Mc;
import io.duskz.client.util.SilentRot;

/**
 * Central registry: owns every module, polls keybinds (GLFW), dispatches
 * ticks, flushes silent-rotation packets and tracks the friend list.
 */
public final class ModuleManager {
	private static ModuleManager instance;
	private static ConfigManager config;

	private final List<Module> modules = new ArrayList<>();
	private final Map<String, Module> byName = new HashMap<>();
	private final Map<Module, Boolean> bindState = new HashMap<>();
	private Set<String> friends = new HashSet<>();
	private boolean loading;
	private long tickCounter;
	private boolean guiKeyWasDown;

	public static ModuleManager create() {
		instance = new ModuleManager();
		config = new ConfigManager();
		return instance;
	}

	public static ModuleManager getInstance() {
		return instance;
	}

	public static ConfigManager getConfig() {
		return config;
	}

	public void register(Module... toRegister) {
		for (Module m : toRegister) {
			this.modules.add(m);
			this.byName.put(m.getName().toLowerCase(Locale.ROOT), m);
		}
	}

	public List<Module> getModules() {
		return this.modules;
	}

	public List<Module> getModules(ModuleCategory category) {
		List<Module> out = new ArrayList<>();
		for (Module m : this.modules) {
			if (m.getCategory() == category) {
				out.add(m);
			}
		}
		return out;
	}

	public Module getByName(String name) {
		if (name == null) {
			return null;
		}
		return this.byName.get(name.toLowerCase(Locale.ROOT));
	}

	@SuppressWarnings("unchecked")
	public <T extends Module> T get(Class<T> type) {
		for (Module m : this.modules) {
			if (type.isInstance(m)) {
				return (T) m;
			}
		}
		return null;
	}

	public boolean isLoading() {
		return this.loading;
	}

	void setLoading(boolean loading) {
		this.loading = loading;
	}

	public long getTickCounter() {
		return this.tickCounter;
	}

	// ---------------------------------------------------------------- friends

	public Set<String> getFriends() {
		return this.friends;
	}

	void setFriends(Set<String> friends) {
		this.friends = friends == null ? new HashSet<>() : friends;
	}

	public boolean addFriend(String name) {
		if (name == null || name.isEmpty()) {
			return false;
		}
		boolean added = this.friends.add(name.toLowerCase(Locale.ROOT));
		if (added) {
			getConfig().markDirty();
		}
		return added;
	}

	public boolean removeFriend(String name) {
		if (name == null) {
			return false;
		}
		boolean removed = this.friends.remove(name.toLowerCase(Locale.ROOT));
		if (removed) {
			getConfig().markDirty();
		}
		return removed;
	}

	public boolean isFriend(String name) {
		return name != null && this.friends.contains(name.toLowerCase(Locale.ROOT));
	}

	public boolean isFriend(Entity entity) {
		if (entity instanceof PlayerEntity player) {
			return isFriend(player.getGameProfile().getName());
		}
		return false;
	}

	// ------------------------------------------------------------------- binds

	/** Encoded bind pressed state. bind: -1 none, >=0 GLFW key, <=-2 mouse (-2-button). */
	public static boolean isBindDown(int bind) {
		if (bind == -1) {
			return false;
		}
		long handle = Mc.windowHandle();
		if (handle == 0L) {
			return false;
		}
		if (bind >= 0) {
			return GLFW.glfwGetKey(handle, bind) == GLFW.GLFW_PRESS;
		}
		int button = -2 - bind;
		return GLFW.glfwGetMouseButton(handle, button) == GLFW.GLFW_PRESS;
	}

	public static boolean isKeyDown(int glfwKeyCode) {
		long handle = Mc.windowHandle();
		return handle != 0L && glfwKeyCode >= 0 && GLFW.glfwGetKey(handle, glfwKeyCode) == GLFW.GLFW_PRESS;
	}

	public static String bindName(int bind) {
		if (bind == -1) {
			return "Bind";
		}
		if (bind >= 0) {
			try {
				InputUtil.Key key = InputUtil.fromKeyCode(new KeyInput(bind, 0, 0));
				String text = key.getLocalizedText().getString();
				if (text != null && !text.isEmpty()) {
					return text;
				}
			} catch (RuntimeException ignored) {
			}
			return "Key " + bind;
		}
		int button = -2 - bind;
		return "Mouse " + (button + 1);
	}

	public void playToggleSound(boolean enabling) {
		ClickGuiModule gui = get(ClickGuiModule.class);
		if (gui != null && gui.isClickSoundEnabled()) {
			Mc.playUiClick(enabling ? gui.getClickPitch() : gui.getClickPitch() * 0.82f, gui.getMasterVolume());
		}
	}

	// -------------------------------------------------------------------- tick

	public void onClientTick(MinecraftClient client) {
		this.tickCounter++;

		// ClickGUI open/close key (default Right Shift), polled.
		ClickGuiModule guiModule = get(ClickGuiModule.class);
		if (guiModule != null) {
			int guiBind = guiModule.getBind();
			boolean down = isBindDown(guiBind);
			boolean inGui = client.currentScreen instanceof ClickGuiScreen;
			if (down && !this.guiKeyWasDown) {
				if (inGui) {
					client.setScreen(null);
				} else if (client.currentScreen == null) {
					guiModule.openGui();
				}
			}
			this.guiKeyWasDown = down;
		}

		// Module binds (rising edge). Skipped while typing in screens other than our GUI.
		boolean canBind = client.currentScreen == null || client.currentScreen instanceof ClickGuiScreen;
		if (canBind) {
			for (Module module : this.modules) {
				// The Click GUI pseudo-module is handled above.
				if (module instanceof ClickGuiModule) {
					continue;
				}
				int bind = module.getBind();
				if (bind == -1) {
					continue;
				}
				boolean down = isBindDown(bind);
				boolean was = this.bindState.getOrDefault(module, Boolean.FALSE);
				if (module.isHoldBind()) {
					// Hold-to-activate: never toggles; onTick runs while held (see below).
					this.bindState.put(module, down);
					continue;
				}
				if (down && !was) {
					if (module.isActivation()) {
						module.onActivate();
					} else {
						module.toggle();
					}
				}
				this.bindState.put(module, down);
			}
		} else {
			// Keep state in sync so keys pressed inside other screens do not fire on close.
			for (Module module : this.modules) {
				if (module.getBind() != -1) {
					this.bindState.put(module, isBindDown(module.getBind()));
				}
			}
		}

		// Module ticks.
		for (Module module : this.modules) {
			if (module.isEnabled() || module.isActivation()
				|| (module.isHoldBind() && module.getBind() != -1 && isBindDown(module.getBind()))) {
				try {
					module.onTick();
				} catch (RuntimeException e) {
					// A faulty module must never crash the client tick.
					System.err.println("[DuskZ] Error in module " + module.getName() + ": " + e);
				}
			}
		}

		// Flush silent rotation as a movement packet (after the vanilla one for this tick).
		ClientPlayerEntity player = Mc.player();
		if (player != null && SilentRot.isActive(this.tickCounter) && client.getNetworkHandler() != null) {
			try {
				client.getNetworkHandler().sendPacket(new PlayerMoveC2SPacket.Full(
					player.getX(), player.getY(), player.getZ(),
					SilentRot.yaw(), SilentRot.pitch(),
					player.isOnGround(), player.horizontalCollision));
			} catch (RuntimeException ignored) {
			}
		}
		if (SilentRot.isActiveEver() && !SilentRot.isActive(this.tickCounter)) {
			SilentRot.clear();
		}

		if (getConfig() != null) {
			getConfig().tick();
		}
	}

	/** Instant bind name lookup used by the ArrayList/Keybinds HUDs. */
	public String bindingText(Module module) {
		return module.getBind() == -1 ? "" : bindName(module.getBind());
	}
}
