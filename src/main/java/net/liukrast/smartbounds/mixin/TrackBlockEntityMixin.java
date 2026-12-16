package net.liukrast.smartbounds.mixin;

import com.simibubi.create.content.trains.track.BezierConnection;
import com.simibubi.create.content.trains.track.TrackBlockEntity;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import net.liukrast.smartbounds.SmartBoundsConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

@Mixin(value = TrackBlockEntity.class, remap = false)
public abstract class TrackBlockEntityMixin extends SmartBlockEntity {
    @Shadow(remap = false) Map<BlockPos, BezierConnection> connections;

    @Unique
    private AABB smart_bounds$box;

    public TrackBlockEntityMixin(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Inject(method = "getRenderBoundingBox", at = @At("HEAD"), cancellable = true, remap = false)
    private void getRenderBoundingBox(CallbackInfoReturnable<AABB> cir) {
        if(!SmartBoundsConfig.enabled(SmartBoundsConfig.TRACKS)) return;
        if(smart_bounds$box == null) {
            AABB box = new AABB(worldPosition);
            for(BezierConnection connection : connections.values())
                box = box.minmax(connection.getBounds().inflate(1));
            smart_bounds$box = box;
        }
        cir.setReturnValue(smart_bounds$box);
    }

    @Inject(method = "read", at = @At("TAIL"), remap = false)
    private void read(CompoundTag tag, boolean clientPacket, CallbackInfo ci) {
        smart_bounds$box = null;
    }

    @Inject(method = "addConnection", at = @At("TAIL"), remap = false)
    private void connectionsChanged(BezierConnection connection, CallbackInfo ci) {
        smart_bounds$box = null;
    }

    @Inject(method = "removeConnection", at = @At("TAIL"), remap = false)
    private void connectionRemoved(BlockPos pos, CallbackInfo ci) {
        smart_bounds$box = null;
    }
}
