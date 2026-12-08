/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.epicendupdate.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

import net.mcreator.epicendupdate.block.EndTungstenOreBlock;
import net.mcreator.epicendupdate.EpicendupdateMod;

import java.util.function.Function;

public class EpicendupdateModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(EpicendupdateMod.MODID);
	public static final DeferredBlock<Block> END_TUNGSTEN_ORE;
	static {
		END_TUNGSTEN_ORE = register("end_tungsten_ore", EndTungstenOreBlock::new);
	}

	// Start of user code block custom blocks
	// End of user code block custom blocks
	private static <B extends Block> DeferredBlock<B> register(String name, Function<BlockBehaviour.Properties, ? extends B> supplier) {
		return REGISTRY.registerBlock(name, supplier);
	}
}