package com.p1770;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

import java.util.Map;


@ConfigGroup(P1770Config.GROUP)
public interface P1770Config extends Config
{
	String GROUP = "P1770";

	@ConfigItem(
			keyName = "pluginDataJSON",
			name = "Plugin data.",
			description = "Before editing, close this interface and turn plugin off."
	)

	default String getPluginDataJSON() {
		return new P1770DataHandler(
					Map.of("Obor", 0, "Bryo", 0),
					Map.of("Glub", 0, "Bess", 0),
					Map.of(
							"Obor", Map.of("Glub", 0.0005649717514124293),
							"Bryo", Map.of("Bess", 0.0005649717514124293)
					),
					Map.of(7416, "Obor", 8195, "Bryo"),
					Map.of(20756, "Glub", 22372, "Bess")
		).toJSON();
	}

	@ConfigItem(
			keyName = "pluginDataJSON",
			name = "",
			description = ""
	)
	void setPluginDataJSON(String json);
}
