package net.hallscribe.hallscribeswilds.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.hallscribe.hallscribeswilds.block.HWBlocks;
import net.hallscribe.hallscribeswilds.tags.HWTags;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;

import java.util.concurrent.CompletableFuture;

public class HWRecipeProvider extends FabricRecipeProvider {
    public HWRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {

                woodFromLogs(HWBlocks.CYPRESS_WOOD, HWBlocks.CYPRESS_LOG);
                woodFromLogs(HWBlocks.STRIPPED_CYPRESS_WOOD, HWBlocks.STRIPPED_CYPRESS_LOG);
                planksFromLogs(HWBlocks.CYPRESS_PLANKS, HWTags.Items.CYPRESS_LOGS, 4);

                addWoodVariants(HWBlocks.CYPRESS_PLANKS, HWBlocks.CYPRESS_STAIRS, HWBlocks.CYPRESS_SLAB, HWBlocks.CYPRESS_DOOR, HWBlocks.CYPRESS_TRAPDOOR, HWBlocks.CYPRESS_BUTTON, HWBlocks.CYPRESS_PRESSURE_PLATE, HWBlocks.CYPRESS_FENCE, HWBlocks.CYPRESS_FENCE_GATE);

                addBlockVariant(HWBlocks.RAFFY, HWBlocks.POLISHED_RAFFY);
                addBlockVariant(HWBlocks.POLISHED_RAFFY, HWBlocks.POLISHED_RAFFY_BRICKS);

                addStoneVariants(HWBlocks.RAFFY, HWBlocks.RAFFY_STAIRS, HWBlocks.RAFFY_SLAB, HWBlocks.RAFFY_WALL);
                addStoneVariants(HWBlocks.COBBLED_RAFFY, HWBlocks.COBBLED_RAFFY_STAIRS, HWBlocks.COBBLED_RAFFY_SLAB, HWBlocks.COBBLED_RAFFY_WALL);
                addStoneVariants(HWBlocks.POLISHED_RAFFY, HWBlocks.POLISHED_RAFFY_STAIRS, HWBlocks.POLISHED_RAFFY_SLAB, HWBlocks.POLISHED_RAFFY_WALL);
                addStoneVariants(HWBlocks.POLISHED_RAFFY_BRICKS, HWBlocks.POLISHED_RAFFY_BRICK_STAIRS, HWBlocks.POLISHED_RAFFY_BRICK_SLAB, HWBlocks.POLISHED_RAFFY_BRICK_WALL);

                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, HWBlocks.RAFFY_STAIRS, HWBlocks.RAFFY);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, HWBlocks.RAFFY_SLAB, HWBlocks.RAFFY);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, HWBlocks.RAFFY_WALL, HWBlocks.RAFFY);

                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, HWBlocks.COBBLED_RAFFY_STAIRS, HWBlocks.COBBLED_RAFFY);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, HWBlocks.COBBLED_RAFFY_SLAB, HWBlocks.COBBLED_RAFFY);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, HWBlocks.COBBLED_RAFFY_WALL, HWBlocks.COBBLED_RAFFY);

                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, HWBlocks.POLISHED_RAFFY_STAIRS, HWBlocks.POLISHED_RAFFY);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, HWBlocks.POLISHED_RAFFY_SLAB, HWBlocks.POLISHED_RAFFY);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, HWBlocks.POLISHED_RAFFY_WALL, HWBlocks.POLISHED_RAFFY);

                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, HWBlocks.POLISHED_RAFFY_BRICK_STAIRS, HWBlocks.POLISHED_RAFFY_BRICKS);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, HWBlocks.POLISHED_RAFFY_BRICK_SLAB, HWBlocks.POLISHED_RAFFY_BRICKS);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, HWBlocks.POLISHED_RAFFY_BRICK_WALL, HWBlocks.POLISHED_RAFFY_BRICKS);

            }

            private void addBlockVariant(ItemLike base, ItemLike variant) {
                saveRecipe(shaped(RecipeCategory.BUILDING_BLOCKS, variant, 4)
                        .pattern("##")
                        .pattern("##")
                        .define('#', base), base);
            }

            private void addStoneVariants(ItemLike base, ItemLike stairs, ItemLike slab, ItemLike walls) {
                saveRecipe(shaped(RecipeCategory.BUILDING_BLOCKS, stairs, 4)
                        .pattern("#  ")
                        .pattern("## ")
                        .pattern("###")
                        .define('#', base), base);
                saveRecipe(shaped(RecipeCategory.BUILDING_BLOCKS, slab, 6)
                        .pattern("###")
                        .define('#', base), base);
                saveRecipe(shaped(RecipeCategory.BUILDING_BLOCKS, walls, 6)
                        .pattern("###")
                        .pattern("###")
                        .define('#', base), base);
            }

            private void addWoodVariants(ItemLike base, ItemLike stairs, ItemLike slab, ItemLike door, ItemLike trapdoors, ItemLike button, ItemLike pressurePlate, ItemLike fence, ItemLike fenceGate) {
                saveRecipe(shaped(RecipeCategory.BUILDING_BLOCKS, stairs, 4)
                        .pattern("#  ")
                        .pattern("## ")
                        .pattern("###")
                        .define('#', base), base);
                saveRecipe(shaped(RecipeCategory.BUILDING_BLOCKS, slab, 6)
                        .pattern("###")
                        .define('#', base), base);
                saveRecipe(shaped(RecipeCategory.BUILDING_BLOCKS, door, 3)
                        .pattern("##")
                        .pattern("##")
                        .pattern("##")
                        .define('#', base), base);
                saveRecipe(shaped(RecipeCategory.BUILDING_BLOCKS, trapdoors, 2)
                        .pattern("###")
                        .pattern("###")
                        .define('#', base), base);
                saveRecipe(shaped(RecipeCategory.BUILDING_BLOCKS, button, 1)
                        .pattern("#")
                        .define('#', base), base);
                saveRecipe(shaped(RecipeCategory.BUILDING_BLOCKS, pressurePlate, 1)
                        .pattern("##")
                        .define('#', base), base);
                saveRecipe(shaped(RecipeCategory.BUILDING_BLOCKS, fence, 3)
                        .pattern("#S#")
                        .pattern("#S#")
                        .define('#', base)
                        .define('S', Items.STICK), base);
                saveRecipe(shaped(RecipeCategory.BUILDING_BLOCKS, fenceGate, 1)
                        .pattern("S#S")
                        .pattern("S#S")
                        .define('#', base)
                        .define('S', Items.STICK), base);
            }

            private void saveRecipe(ShapedRecipeBuilder recipe, ItemLike unlockItem) {
                recipe.unlockedBy(getHasName(unlockItem), has(unlockItem));
                recipe.save(output, recipe.defaultId());

            }
        };
    }

    @Override
    public String getName() {
        return "TutorialMod Recipes";
    }
}
