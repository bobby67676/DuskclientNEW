package io.duskz.client.module.player;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.gui.screen.DeathScreen;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Mc;

/** Respawns automatically after death. Ported from Mochi AutoRespawnModule. */
public class AutoRespawnModule extends Module {
	private final NumberSetting delayTicks = new NumberSetting("Delay (ticks)", 0.0, 40.0, 0.0, 1.0);

	private int deathsSeen;

	public AutoRespawnModule() {
		super("Auto Respawn", "Respawns you automatically after death.", ModuleCategory.PLAYER);
		addSettings(this.delayTicks);
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		if (player == null) {
			this.deathsSeen = 0;
			return;
		}
		if (Mc.mc().currentScreen instanceof DeathScreen) {
			this.deathsSeen++;
			if (this.deathsSeen > this.delayTicks.getValue() && Mc.mc().getNetworkHandler() != null) {
				Mc.mc().getNetworkHandler().sendPacket(new ClientCommandC2SPacket(ClientCommandC2SPacket.Mode.PERFORM_RESPAWN));
				this.deathsSeen = 0;
			}
		} else {
			this.deathsSeen = 0;
		}
	}
}
