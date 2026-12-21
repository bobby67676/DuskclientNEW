package io.duskz.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleManager;
import io.duskz.client.core.Notifications;
import io.duskz.client.module.combat.*;
import io.duskz.client.module.misc.*;
import io.duskz.client.module.movement.*;
import io.duskz.client.module.player.*;
import io.duskz.client.module.render.*;

/**
 * DuskZ Client entrypoint (v0.4.1). Registers every ported module, the HUD
 * overlay, commands and lifecycle hooks exactly once.
 */
public final class DuskzClient implements ClientModInitializer {
	public static final String MOD_ID = "duskz";
	public static final String NAME = "DuskZ Client";
	public static final String VERSION = "0.4.1";
	public static final Logger LOGGER = LoggerFactory.getLogger("DuskZ");

	private boolean initialized;

	@Override
	public void onInitializeClient() {
		if (this.initialized) {
			return;
		}
		this.initialized = true;

		ModuleManager manager = ModuleManager.create();
		try {
			manager.register(
			// Combat
			new AimAssistModule(), new TriggerBotModule(), new AutoCrystalModule(),
			new AutoHitCrystalModule(), new AutoWebModule(), new AutoAnchorModule(),
			new BreachSwapModule(), new AutoMaceModule(), new AutoStunModule(),
			new TotemHitModule(), new SpearReachModule(), new HitSelectModule(),
			new AutoComboModule(), new AntiMissModule(), new RightClickShieldModule(),
			new PearlCatchModule(), new PearlSwitchModule(), new AutoDrainModule(),
			new HitCobModule(), new HitFxModule(), new KnockbackDisplaceModule(),
			new LungeSwapModule(), new SilentSafeAnchorModule(), new KeyAnchorModule(),
			new DiveBombModule(), new InstaCartModule(), new XbowCartModule(),
			new AnchorModule(), new SwingSpeedModule(),
			// Render
			new WatermarkModule(), new StatsModule(), new CoordinatesModule(),
			new PotionsModule(), new ArmorModule(), new KeystrokesModule(),
			new ArrayListModule(), new KeybindsModule(), new TargetHudModule(),
			new DynamicIslandModule(), new ESPModule(), new NametagsModule(),
			new TracersModule(), new TargetEspModule(), new TrajectoriesModule(),
			new JumpCirclesModule(), new LightEspModule(), new AimVisualizerModule(),
			new AntiDebuffModule(), new NoHurtCamModule(), new NoRenderModule(),
			new FreecamModule(), new FullBrightModule(), new AmbienceModule(),
			new ZoomModule(), new OutlineEspModule(), new OutlinesModule(),
			// Player
			new AutoTotemModule(), new TotemHandModule(), new AutoPotModule(),
			new PotRefillModule(), new AutoToolModule(), new AttributeMineModule(),
			new AutoBuffModule(), new ReBuffNotifierModule(), new FastXpModule(),
			new ElytraSwapModule(), new BlockBruteforcerModule(), new AntiTrapModule(),
			new AutoEatModule(), new AutoRespawnModule(), new AutoMlgModule(),
			new AutoWindChargeModule(), new HoverTotemModule(), new KeyLavaModule(),
			new KeyPearlModule(), new AutoCartRefillModule(), new NoBreakDelayModule(),
			// Movement
			new SprintModule(), new VelocityModule(), new NoJumpDelayModule(),
			new GuiMoveModule(), new KeepSprintModule(), new JumpResetModule(),
			new MoveFixModule(), new SpeedModule(), new ScaffoldModule(),
			new ElytraFlyModule(), new SnapTapModule(),
			// Misc
			new ClickGuiModule(), new NotificationsModule(), new FriendsModule(),
			new ChestStealerModule(), new InvManagerModule(), new AutoMendModule(),
			new PanicModule(), new TimerModule(), new AutoPlayModule(),
			new CapesModule(), new KeyChargeModule(), new ClickSimulationModule(),
			new AutoReconnectModule(), new MouseTweaksModule(), new NickModule(),
			new SelfDestructModule()
			);
		} catch (Throwable e) {
			LOGGER.error("Module registration failed; continuing with partial module set", e);
		}

		// Sensible first-run defaults (a saved config overrides these).
		for (Class<? extends Module> type : HUD_DEFAULTS) {
			Module module = manager.get(type);
			if (module != null) {
				module.setEnabled(true);
			}
		}

		try {
			manager.getConfig().init();
		} catch (Throwable e) {
			LOGGER.error("Config init failed", e);
		}

		try {
			HudElementRegistry.addLast(Identifier.of(MOD_ID, "hud"), (context, tickCounter) -> {
			if (manager.isLoading()) {
				return;
			}
			for (Module module : manager.getModules()) {
				if (module.isEnabled()) {
					try {
						module.onHudRender(context, tickCounter);
					} catch (RuntimeException e) {
						LOGGER.error("HUD render error in {}", module.getName(), e);
					}
				}
			}
			try {
				Notifications.render(context);
			} catch (RuntimeException e) {
				LOGGER.error("Notification render error", e);
			}
		});
		} catch (Throwable e) {
			LOGGER.error("HUD registration failed", e);
		}

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			try {
				manager.onClientTick(client);
			} catch (RuntimeException e) {
				LOGGER.error("Client tick error", e);
			}
		});

		ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
			try {
				manager.getConfig().saveNow();
			} catch (RuntimeException e) {
				LOGGER.error("Config save on shutdown failed", e);
			}
		});

		try {
			DuskzCommands.register();
		} catch (Throwable e) {
			LOGGER.error("Command registration failed", e);
		}

		LOGGER.info("{} v{} loaded ({} modules)", NAME, VERSION, manager.getModules().size());
	}

	@SuppressWarnings("unchecked")
	private static final Class<? extends Module>[] HUD_DEFAULTS = new Class[] {
		WatermarkModule.class, StatsModule.class, CoordinatesModule.class,
		ArrayListModule.class, KeybindsModule.class, TargetHudModule.class,
		PotionsModule.class, ArmorModule.class, DynamicIslandModule.class
	};
}
