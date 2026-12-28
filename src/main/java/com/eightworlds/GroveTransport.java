package com.eightworlds;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityType;
import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SignItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.StandingSignBlock;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

public final class GroveTransport {
    public static final List<EntityType<Boat>> BOAT_TYPES = new ArrayList<>();
    public static final Map<EntityType<?>, Item> BOAT_ITEMS = new HashMap<>();
    private static final List<Item> SIGNS = new ArrayList<>();
    private static final List<Item> BOATS = new ArrayList<>();

    private static Block registerBlock(String name, Block block) {
        return Registry.register(BuiltInRegistries.BLOCK, EightWorlds.id(name), block);
    }

    private static Item registerItem(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, EightWorlds.id(name), item);
    }

    public static void init() {
        for (String world : Worlds.IDS) {
            String wood = world + "_oak";
            var type = WoodTypeBuilder.copyOf(WoodType.OAK).register(EightWorlds.id(wood), BlockSetType.OAK);
            var properties = BlockBehaviour.Properties.of().strength(1.0F).sound(SoundType.WOOD)
                    .noCollission().noOcclusion();
            Block standing = registerBlock(wood + "_sign", new StandingSignBlock(type, properties));
            Block wall = registerBlock(wood + "_wall_sign", new WallSignBlock(type,
                    BlockBehaviour.Properties.of().strength(1.0F).sound(SoundType.WOOD).noCollission().noOcclusion()));
            ((FabricBlockEntityType) BlockEntityType.SIGN).addSupportedBlock(standing);
            ((FabricBlockEntityType) BlockEntityType.SIGN).addSupportedBlock(wall);
            SignItem sign = new SignItem(new Item.Properties().stacksTo(16), standing, wall);
            registerItem(wood + "_sign", sign);
            sign.registerBlocks(Item.BY_BLOCK, sign);
            SIGNS.add(sign);

            String boatName = wood + "_boat";
            var boatType = EntityType.Builder.<Boat>of(GroveBoat::new, MobCategory.MISC)
                    .sized(1.375F, 0.5625F).clientTrackingRange(10)
                    .build(EightWorlds.id(boatName).toString());
            Registry.register(BuiltInRegistries.ENTITY_TYPE, EightWorlds.id(boatName), boatType);
            BOAT_TYPES.add(boatType);
            Item boat = registerItem(boatName, new GroveBoatItem(boatType, new Item.Properties().stacksTo(1)));
            BOAT_ITEMS.put(boatType, boat);
            BOATS.add(boat);
        }
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS)
                .register(entries -> SIGNS.forEach(entries::accept));
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
                .register(entries -> BOATS.forEach(entries::accept));
    }

    private GroveTransport() {}
}
