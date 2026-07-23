package com.p1770;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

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
		return "{\n" +
				"  \"killCounts\": {\n" +
				"    \"Bryo\": 0,\n" +
				"    \"Obor\": 0\n" +
				"  },\n" +
				"  \"dropCounts\": {\n" +
				"    \"Bess\": 0,\n" +
				"    \"Glub\": 0\n" +
				"  },\n" +
				"  \"npcItemDropChances\": {\n" +
				"    \"Bryo\": {\n" +
				"      \"Bess\": 5.649717514124293E-4\n" +
				"    },\n" +
				"    \"Obor\": {\n" +
				"      \"Glub\": 5.649717514124293E-4\n" +
				"    }\n" +
				"  },\n" +
				"  \"npcIdResolver\": {\n" +
				"    \"7416\": \"Obor\",\n" +
				"    \"8195\": \"Bryo\"\n" +
				"  },\n" +
				"  \"itemIdResolver\": {\n" +
				"    \"22372\": \"Bess\",\n" +
				"    \"20756\": \"Glub\"\n" +
				"  }\n" +
				"}";
	}

	@ConfigItem(
			keyName = "pluginDataJSON",
			name = "",
			description = ""
	)
	void setPluginDataJSON(String json);
}
