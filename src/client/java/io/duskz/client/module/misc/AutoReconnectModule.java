package io.duskz.client.module.misc;

import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.Notifications;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Mc;

/** Automatically reconnects to the last server after a disconnect. Ported from Mochi AutoReconnectModule. */
public class AutoReconnectModule extends Module {
	private final NumberSetting delaySeconds = new NumberSetting("Delay (s)", 0.5, 30.0, 3.0, 0.5);
	private final BooleanSetting notify = new BooleanSetting("Notify", true);

	private ServerInfo lastServer;
	private boolean wasInGame;
	private long reconnectAtTick = -1;
	private boolean notified;

	public AutoReconnectModule() {
		super("Auto Reconnect", "Reconnects to the last server after disconnecting.", ModuleCategory.MISC);
		addSettings(this.delaySeconds, this.notify);
	}

	@Override
	public void onTick() {
		if (Mc.mc() == null) {
			return;
		}
		boolean inGame = Mc.inGame();
		if (inGame) {
			try {
				ServerInfo current = Mc.mc().getCurrentServerEntry();
				if (current != null) {
					this.lastServer = current;
				}
			} catch (RuntimeException ignored) {
			}
			this.wasInGame = true;
			this.reconnectAtTick = -1;
			this.notified = false;
			return;
		}
		if (this.wasInGame && this.lastServer != null && !this.lastServer.isLocal()) {
			this.wasInGame = false;
			this.reconnectAtTick = tickCount() + (long) (this.delaySeconds.getValue() * 20.0);
			if (this.notify.getValue() && !this.notified) {
				Notifications.push("Auto Reconnect", "Reconnecting to " + this.lastServer.name + " in " + this.delaySeconds.getValue() + "s");
				this.notified = true;
			}
		}
		if (this.reconnectAtTick >= 0 && tickCount() >= this.reconnectAtTick && this.lastServer != null) {
			this.reconnectAtTick = -1;
			try {
				ServerAddress address = ServerAddress.parse(this.lastServer.address);
				ConnectScreen.connect(Mc.mc().currentScreen, Mc.mc(), address, this.lastServer, false, null);
			} catch (RuntimeException e) {
				Notifications.push("Auto Reconnect", "Failed to reconnect");
			}
		}
	}
}
