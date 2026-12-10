package net.lemon.tpap.datagen;

import net.lemon.tpap.TPAP;
import net.lemon.tpap.registry.ModItems;
import net.lemon.tpap.util.AddItemModifier;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.data.GlobalLootModifierProvider;
import net.minecraftforge.common.loot.LootTableIdCondition;

public class ModGlobalLootModifiersProvider extends GlobalLootModifierProvider {
    public ModGlobalLootModifiersProvider(PackOutput output) {
        super(output, TPAP.MODID);
    }

    @Override
    protected void start() {
        add("blueprint_from_jungle_temple", new AddItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/jungle_temple")).build() }, ModItems.BLUEPRINT.get(), true));
    }
}
