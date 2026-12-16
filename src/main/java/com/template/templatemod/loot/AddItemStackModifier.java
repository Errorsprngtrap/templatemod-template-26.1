package com.template.templatemod.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;

public class AddItemStackModifier extends LootModifier {
    /**
     * Constructs a LootModifier.
     *
     * @param conditions
     * @param priority
     */

    public static final MapCodec<AddItemStackModifier> CODEC = RecordCodecBuilder.mapCodec((instance) ->
            LootModifier.codecStart(instance).and(
                    ItemStackTemplate.CODEC.fieldOf("stack").forGetter(inst -> inst.itemStack))
                    .apply(instance,AddItemStackModifier::new)
    );

    private final ItemStackTemplate itemStack;

    public AddItemStackModifier(LootItemCondition[] conditions, int priority,ItemStackTemplate itemStack) {
        super(conditions, priority);
        this.itemStack = itemStack;
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        for(LootItemCondition lootCondition : this.conditions) {
            if (!lootCondition.test(context)) {
                return generatedLoot;
            }
        }

        generatedLoot.add(itemStack.create());
        return generatedLoot;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}
