package net.fabricmc.example.mixin;

import io.netty.buffer.ByteBuf;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PacketByteBuf.class)
public abstract class PacketByteBufMixin {

    @Redirect(method = "writeItemStack",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/network/PacketByteBuf;writeByte(I)Lio/netty/buffer/ByteBuf;"))
    private ByteBuf unl$writeCount(PacketByteBuf buf, int count) {
        return buf.writeVarInt(count);
    }

    @Inject(method = "readItemStack", at = @At("HEAD"), cancellable = true)
    private void unl$readItemStack(CallbackInfoReturnable<ItemStack> cir) {
        PacketByteBuf self = (PacketByteBuf) (Object) this;
        if (!self.readBoolean()) {
            cir.setReturnValue(ItemStack.EMPTY);
            return;
        }
        int id = self.readVarInt();
        int count = self.readVarInt();
        ItemStack stack = new ItemStack(Item.byRawId(id), count);
        stack.setNbt(self.readNbt());
        cir.setReturnValue(stack);
    }
}
