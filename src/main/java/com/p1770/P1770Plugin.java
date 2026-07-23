package com.p1770;

import com.google.gson.Gson;
import com.google.inject.Provides;
import javax.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.ChatMessageType;
import net.runelite.api.Client;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.events.ServerNpcLoot;
import net.runelite.client.game.ItemStack;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;

import java.util.Collection;

@Slf4j
@PluginDescriptor(
	name = "P1770",
	description = "A trivial, supplementary luck-tracker for Bryophyta-like grinds."
)
public class P1770Plugin extends Plugin
{
	@Inject
	private Client client;

	@Inject
	private P1770Config config;

	@Inject
	private ConfigManager configManager;

	@Inject
	private Gson GSON;

	private P1770DataHandler p1770DataHandler;

	@Subscribe
	public void onServerNpcLoot(final ServerNpcLoot event) {
		final int npcId = event.getComposition().getId();
		final Collection<ItemStack> items = event.getItems();

		this.p1770DataHandler.registerLoot(npcId, items);
		client.addChatMessage(
				ChatMessageType.GAMEMESSAGE, "",
				this.p1770DataHandler.summaryMessage(npcId), null
		);
	}

	@Override
	protected void startUp() {
		this.p1770DataHandler = GSON.fromJson(config.getPluginDataJSON(), P1770DataHandler.class);
	}

	@Override
	protected void shutDown() {
		config.setPluginDataJSON(GSON.newBuilder().setPrettyPrinting().create().toJson(this.p1770DataHandler));
	}

	@Provides
	P1770Config provideConfig(ConfigManager configManager) {
		return configManager.getConfig(P1770Config.class);
	}
}
