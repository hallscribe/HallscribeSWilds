package net.hallscribe.hallscribeswilds.tags;

import net.hallscribe.hallscribeswilds.HallscribeSWilds;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class HWTags {
    public static class Blocks {
        public static final TagKey<Block> CYPRESS_LOGS = createTag("cypress_logs");
        public static final TagKey<Block> RAFFY_BLOCKS = createTag("raffy_blocks");

        private static TagKey<Block> createTag(String name) {
            return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(HallscribeSWilds.MOD_ID, name));
        }
    }

    public static class Items {
        public static final TagKey<Item> CYPRESS_LOGS = createTag("cypress_logs");
        public static final TagKey<Item> RAFFY = createTag("raffy");

        private static TagKey<Item> createTag(String name) {
            return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(HallscribeSWilds.MOD_ID, name));
        }
    }
}
