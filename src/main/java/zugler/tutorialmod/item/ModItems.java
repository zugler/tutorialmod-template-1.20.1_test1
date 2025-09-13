package zugler.tutorialmod.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import zugler.tutorialmod.Tutorialmod;

public class ModItems {
public static final Item FIRE_WAND = registerItem("fire_wand", new Item(new Item.Settings().maxCount(1)));
public static final Item CRIMSON_STAFF = registerItem("crimson_staff", new Item(new Item.Settings()));
public static final Item GRAND_CRIMSON_STAFF = registerItem("grand_crimson_staff", new Item(new Item.Settings()));

private static Item registerItem(String name, Item item) {
    return Registry.register(Registries.ITEM, Identifier.of(Tutorialmod.MOD_ID, name), item);
}
    public static void registerModItems() {
        Tutorialmod.LOGGER.info("registering Mod Items for" + Tutorialmod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries ->{
            entries.add(FIRE_WAND);
            entries.add(CRIMSON_STAFF);
            entries.add(GRAND_CRIMSON_STAFF);
        });
}


    }

