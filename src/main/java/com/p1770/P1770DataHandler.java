package com.p1770;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.runelite.client.game.ItemStack;
import org.apache.commons.statistics.distribution.BinomialDistribution;

import java.util.Collection;
import java.util.Map;

public final class P1770DataHandler {
    private final Map<String, Integer> killCounts;
    private final Map<String, Integer> dropCounts;
    private final Map<String, Map<String, Double>> npcItemDropChances;
    private final Map<Integer, String> npcIdResolver;
    private final Map<Integer, String> itemIdResolver;

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public P1770DataHandler(
        Map<String, Integer> killCounts,
        Map<String, Integer> dropCounts,
        Map<String, Map<String, Double>> npcItemDropChances,
        Map<Integer, String> npcIdResolver,
        Map<Integer, String> itemIdResolver
    ) {
        this.killCounts = killCounts;
        this.dropCounts = dropCounts;
        this.npcItemDropChances = npcItemDropChances;
        this.npcIdResolver = npcIdResolver;
        this.itemIdResolver = itemIdResolver;
    }

    public static P1770DataHandler fromJSON(String json) {
        return GSON.fromJson(json, P1770DataHandler.class);
    }

    public String toJSON() {
        return GSON.toJson(this);
    }

    public void registerLoot(int npcId, Collection<ItemStack> items) {
        String npcLabel = this.npcIdResolver.get(npcId);
        if (npcLabel != null) {
            this.killCounts.computeIfPresent(npcLabel, (k, v) -> v + 1);
        }

        for (ItemStack item : items) {
            String itemLabel = this.itemIdResolver.get(item.getId());
            if (itemLabel != null) {
                this.dropCounts.computeIfPresent(itemLabel, (k, v) -> v + item.getQuantity());
            }
        }
    }

    public static double chanceBinomialIsAtMost(int n, double p, int m) {
        return BinomialDistribution.of(n, p).cumulativeProbability(m);
    }

    public static double zScoreBinomial(int n, double p, int m) {
       return (m-n*p)*Math.pow(n*p*(1-p), -0.5);
    }

    public String summaryMessage(int npcId) {
        StringBuilder msgBuilder = new StringBuilder();

        String npcLabel = this.npcIdResolver.get(npcId);
        Map<String, Double> dropChances = this.npcItemDropChances.get(npcLabel);
        Integer killCount = this.killCounts.get(npcLabel);

        if ((npcLabel == null) || (dropChances == null) || (killCount == null)) {
            return "";
        }

        msgBuilder.append(String.format("In %d of %s", killCount, npcLabel));

        for (Map.Entry<String, Double> entry : dropChances.entrySet()) {
            String itemLabel = entry.getKey();

            Integer dropCount = this.dropCounts.get(itemLabel);
            if (dropCount == null) {
                continue;
            }

            double dropChance = entry.getValue();

            msgBuilder.append(String.format(
                    ", at %d %s F=%.3f z=%.3f",
                    dropCount,
                    itemLabel,
                    chanceBinomialIsAtMost(killCount, dropChance, dropCount),
                    zScoreBinomial(killCount, dropChance, dropCount)
            ));
        }
        msgBuilder.append(".");

        return msgBuilder.toString();
    }
}