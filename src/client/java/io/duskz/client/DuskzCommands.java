package io.duskz.client;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.text.Text;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleManager;
import io.duskz.client.module.misc.ClickGuiModule;

/** Client commands under /duskz (toggle, bind, friend, config, gui). */
public final class DuskzCommands {
	private DuskzCommands() {
	}

	public static void register() {
		ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
			var root = ClientCommandManager.literal("duskz")
				.then(ClientCommandManager.literal("gui").executes(ctx -> {
					ClickGuiModule gui = ModuleManager.getInstance().get(ClickGuiModule.class);
					if (gui != null) {
						gui.openGui();
					}
					return 1;
				}))
				.then(ClientCommandManager.literal("toggle")
					.then(ClientCommandManager.argument("module", StringArgumentType.string())
						.executes(ctx -> {
							String name = StringArgumentType.getString(ctx, "module");
							Module module = ModuleManager.getInstance().getByName(name);
							if (module == null) {
								ctx.getSource().sendFeedback(Text.literal("§cModule not found: " + name));
								return 0;
							}
							module.toggle();
							ctx.getSource().sendFeedback(Text.literal("§a" + module.getName() + " " + (module.isEnabled() ? "enabled" : "disabled")));
							return 1;
						})))
				.then(ClientCommandManager.literal("bind")
					.then(ClientCommandManager.argument("module", StringArgumentType.string())
						.then(ClientCommandManager.argument("key", StringArgumentType.string())
							.executes(ctx -> {
								String name = StringArgumentType.getString(ctx, "module");
								String key = StringArgumentType.getString(ctx, "key");
								Module module = ModuleManager.getInstance().getByName(name);
								if (module == null) {
									ctx.getSource().sendFeedback(Text.literal("§cModule not found: " + name));
									return 0;
								}
								int bind = parseBind(key);
								module.setBind(bind);
								ModuleManager.getConfig().markDirty();
								ctx.getSource().sendFeedback(Text.literal("§a" + module.getName() + " bind -> " + (bind == -1 ? "none" : ModuleManager.bindName(bind))));
								return 1;
							}))))
				.then(ClientCommandManager.literal("friend")
					.then(ClientCommandManager.literal("add")
						.then(ClientCommandManager.argument("player", StringArgumentType.string())
							.executes(ctx -> {
								String name = StringArgumentType.getString(ctx, "player");
								boolean added = ModuleManager.getInstance().addFriend(name);
								ctx.getSource().sendFeedback(Text.literal(added ? "§aAdded friend " + name : "§eAlready a friend: " + name));
								return 1;
							})))
					.then(ClientCommandManager.literal("remove")
						.then(ClientCommandManager.argument("player", StringArgumentType.string())
							.executes(ctx -> {
								String name = StringArgumentType.getString(ctx, "player");
								boolean removed = ModuleManager.getInstance().removeFriend(name);
								ctx.getSource().sendFeedback(Text.literal(removed ? "§aRemoved friend " + name : "§eNot a friend: " + name));
								return 1;
							})))
					.then(ClientCommandManager.literal("list").executes(ctx -> {
						var friends = ModuleManager.getInstance().getFriends();
						ctx.getSource().sendFeedback(Text.literal("§bFriends (" + friends.size() + "): §f" + String.join(", ", friends)));
						return 1;
					})))
				.then(ClientCommandManager.literal("config")
					.then(ClientCommandManager.literal("save").executes(ctx -> {
						ModuleManager.getConfig().saveNow();
						ctx.getSource().sendFeedback(Text.literal("§aConfig saved."));
						return 1;
					}))
					.then(ClientCommandManager.literal("load").executes(ctx -> {
						ModuleManager.getConfig().load();
						ctx.getSource().sendFeedback(Text.literal("§aConfig loaded."));
						return 1;
					}))
					.then(ClientCommandManager.literal("reset").executes(ctx -> {
						ModuleManager.getConfig().resetToDefaults();
						ctx.getSource().sendFeedback(Text.literal("§aConfig reset to defaults."));
						return 1;
					})))
				.then(ClientCommandManager.literal("modules").executes(ctx -> {
					StringBuilder sb = new StringBuilder("§bModules: ");
					for (Module m : ModuleManager.getInstance().getModules()) {
						sb.append(m.isEnabled() ? "§a" : "§7").append(m.getName()).append("§f, ");
					}
					ctx.getSource().sendFeedback(Text.literal(sb.toString()));
					return 1;
				}))
				.then(ClientCommandManager.literal("help").executes(ctx -> {
					ctx.getSource().sendFeedback(Text.literal(
						"§bDuskZ Client v" + DuskzClient.VERSION + "\n"
							+ "§f/duskz gui - open ClickGUI (Right Shift)\n"
							+ "§f/duskz toggle <module>\n"
							+ "§f/duskz bind <module> <key|none>\n"
							+ "§f/duskz friend add|remove|list [player]\n"
							+ "§f/duskz config save|load|reset\n"
							+ "§f/duskz modules"));
					return 1;
				}))
				.executes(ctx -> {
					ctx.getSource().sendFeedback(Text.literal("§bDuskZ Client v" + DuskzClient.VERSION + " §7- /duskz help"));
					return 1;
				});
			dispatcher.register(root);
		});
	}

	private static int parseBind(String key) {
		if (key == null || key.isEmpty() || key.equalsIgnoreCase("none") || key.equalsIgnoreCase("unbind")) {
			return -1;
		}
		String upper = key.toUpperCase(java.util.Locale.ROOT);
		// Letter/digit keys map to GLFW key codes directly (A=65, 0=48...).
		if (upper.length() == 1) {
			char c = upper.charAt(0);
			if ((c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9')) {
				return c;
			}
		}
		if (upper.startsWith("MOUSE")) {
			try {
				int n = Integer.parseInt(upper.substring(5));
				return -2 - (n - 1);
			} catch (NumberFormatException ignored) {
				return -1;
			}
		}
		return switch (upper) {
			case "SPACE" -> 32;
			case "LSHIFT" -> 340;
			case "RSHIFT" -> 344;
			case "LCTRL" -> 341;
			case "RCTRL" -> 345;
			case "ESCAPE", "ESC" -> 256;
			case "ENTER" -> 257;
			case "TAB" -> 258;
			case "CAPSLOCK" -> 280;
			case "UP" -> 265;
			case "DOWN" -> 264;
			case "LEFT" -> 263;
			case "RIGHT" -> 262;
			case "GRAVE" -> 96;
			default -> -1;
		};
	}
}
