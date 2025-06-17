package com.robim.repairwithstring.mixin;

import net.minecraft.item.Items;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public class CanRepairWithMixin {
    @Inject(at = @At("HEAD"), method = "Lnet/minecraft/item/ItemStack;canRepairWith(Lnet/minecraft/item/ItemStack;)Z", cancellable = true)
    private void injectionCanRepairWith(ItemStack ingredient, CallbackInfoReturnable<Boolean> cir) {
        ItemStack stack = (ItemStack) (Object) this;

        if ((stack.getItem().equals(Items.BOW) || stack.getItem().equals(Items.FISHING_ROD)) && ingredient.getItem().equals(Items.STRING)) {
            cir.setReturnValue(true);
        }
    }
}
