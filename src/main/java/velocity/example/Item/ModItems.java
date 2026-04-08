package velocity.example.Item;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

import java.util.function.Function;

import static velocity.example.Fruits.MOD_ID;

public class ModItems {

    public static final Item TELEPORTER = register(
            "teleporter",
            Item::new,
            new Item.Properties().stacksTo(1)
    );


    public static <T extends Item> T register(
            String name,
            Function<Item.Properties, T> itemFactory,
            Item.Properties settings
    ) {
        ResourceKey<Item> itemKey = ResourceKey.create(
                Registries.ITEM,
                ResourceLocation.parse(MOD_ID + ":" + name)
        );

        T item = itemFactory.apply(settings);

        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }
}