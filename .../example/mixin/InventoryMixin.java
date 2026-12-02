package net.fabricmc.example.mixin;

import net.fabricmc.example.ExampleMod;
import net.minecraft.block.entity.LockableContainerBlockEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.DoubleInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import org.spongepowered.asm.mixin.Implements;
import org.spongepowered.asm.mixin.Interface;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({PlayerInventory.class, SimpleInventory.class, DoubleInventory.class, LockableContainerBlockEntity.class})
@Implements(@Interface(iface = Inventory.class, prefix = "unl$"))
public abstract class InventoryMixin {
    public int unl$getMaxCountPerStack() {
        return ExampleMod.MAX;
    }
}
