package io.github.mmueller96.schematicshaderfix.mixin;

import java.util.concurrent.ConcurrentHashMap;

import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import fi.dy.masa.litematica.render.schematic.buffers.BufferBuilderSchematic;
import fi.dy.masa.litematica.render.schematic.cache.BufferBuilderCache;
import io.github.mmueller96.schematicshaderfix.IrisHelper;

@Mixin(value = BufferBuilderCache.class, remap = false)
public abstract class MixinBufferBuilderCache
{
	@Shadow @Final private ConcurrentHashMap<ChunkSectionLayer, BufferBuilderSchematic> blockBufferBuilders;

	@Inject(method = "getBuilder(Lnet/minecraft/client/renderer/chunk/ChunkSectionLayer;Lcom/mojang/blaze3d/vertex/ByteBufferBuilder;)Lfi/dy/masa/litematica/render/schematic/buffers/BufferBuilderSchematic;",
	        at = @At("HEAD"), cancellable = true)
	private void schematicshaderfix$createExtendedBuilder(ChunkSectionLayer layer, ByteBufferBuilder alloc, CallbackInfoReturnable<BufferBuilderSchematic> cir)
	{
		if (IrisHelper.isShaderActive())
		{
			cir.setReturnValue(this.blockBufferBuilders.computeIfAbsent(layer, key -> IrisHelper.createBlockBufferBuilder(
					() -> new BufferBuilderSchematic(alloc, PrimitiveTopology.QUADS, DefaultVertexFormat.BLOCK))));
		}
	}
}
