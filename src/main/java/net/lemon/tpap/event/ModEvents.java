package net.lemon.tpap.event;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.lemon.tpap.TPAP;
import net.lemon.tpap.item.BlueprintItem;
import net.lemon.tpap.registry.ModBlocks;
import net.lemon.tpap.registry.ModItems;
import net.lemon.tpap.villager.ModVillagers;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;

@Mod.EventBusSubscriber(modid = TPAP.MODID)
public class ModEvents {
    private static List<String> genera = List.copyOf(ModBlocks.GENUS_MAP.keySet());

    @SubscribeEvent
    public  static  void addCustomTrades(VillagerTradesEvent event) {
       if(event.getType() == ModVillagers.SCULPTOR.get()) {
           Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

           trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
                   new ItemStack(Items.EMERALD, 1),
                   new ItemStack(ModItems.SMALL_MOLD.get(),1),
                   2,8,0.02f));

           trades.get(2).add((pTrader, pRandom) -> new MerchantOffer(
                   new ItemStack(Items.EMERALD, 7),
                   new ItemStack(ModItems.HUGE_MOLD.get(),1),
                   5,12,0.02f));

           trades.get(3).add((pTrader, pRandom) -> {
               String genus = genera.get(pRandom.nextInt(genera.size()));
               return new MerchantOffer(
                       new ItemStack(Items.EMERALD, 20),
                       BlueprintItem.forGenus(genus),
                       3, 8, 0.02f);
           });

        }


    }

}
