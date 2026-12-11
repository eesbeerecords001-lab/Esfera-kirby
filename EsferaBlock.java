package com.esferakirby;

import net.minecraft.advancements.Advancement;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class EsferaBlock extends Block {
    // Aproximación de una esfera con cajas (debe coincidir con el modelo block/esfera_de_piedra.json)
    private static final VoxelShape SHAPE = Shapes.or(
            Block.box(2, 3, 4, 14, 9, 12),
            Block.box(4, 3, 2, 12, 9, 14),
            Block.box(5, 0, 5, 11, 12, 11),
            Block.box(3, 2, 3, 13, 10, 13));

    private static final ResourceLocation LOGRO =
            new ResourceLocation(EsferaKirbyMod.MODID, "sonidos_del_pasado");

    public EsferaBlock(Properties properties) {
        super(properties);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                 InteractionHand hand, BlockHitResult hit) {
        if (!level.isClientSide) {
            level.playSound(null, pos, EsferaKirbyMod.ESFERA_KIRBY_SOUND.get(), SoundSource.BLOCKS, 1.0F, 1.0F);

            if (player instanceof ServerPlayer serverPlayer) {
                Advancement logro = serverPlayer.server.getAdvancements().getAdvancement(LOGRO);
                if (logro != null) {
                    serverPlayer.getAdvancements().award(logro, "tocar_esfera");
                }
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
