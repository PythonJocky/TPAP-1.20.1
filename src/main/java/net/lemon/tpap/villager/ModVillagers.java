package net.lemon.tpap.villager;

import com.google.common.collect.ImmutableSet;
import net.lemon.tpap.TPAP;
import net.lemon.tpap.registry.ModBlocks;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.npc.VillagerProfession;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import javax.annotation.concurrent.Immutable;

public class ModVillagers {
    public static final DeferredRegister<PoiType> POI_TYPES =
            DeferredRegister.create(ForgeRegistries.POI_TYPES, TPAP.MODID);
    public static final DeferredRegister<VillagerProfession> VILLAGER_PROFESSIONS =
            DeferredRegister.create(ForgeRegistries.VILLAGER_PROFESSIONS, TPAP.MODID);

    public static final RegistryObject<PoiType> SCULPTOR_POI = POI_TYPES.register("sculptor_poi",
            () -> new PoiType(ImmutableSet.copyOf(ModBlocks.SCULPTORS_STATION.get().getStateDefinition().getPossibleStates()), 1, 1));

    public static final RegistryObject<VillagerProfession> SCULPTOR =
            VILLAGER_PROFESSIONS.register("sculptor", () -> new VillagerProfession("sculptor",
                    holder -> holder.get() == SCULPTOR_POI.get(), holder -> holder.get() == SCULPTOR_POI.get(),
                    ImmutableSet.of(), ImmutableSet.of(), SoundEvents.VILLAGER_WORK_LEATHERWORKER));

    public static void register(IEventBus eventBus) {
        POI_TYPES.register(eventBus);
        VILLAGER_PROFESSIONS.register(eventBus);
    }
}
