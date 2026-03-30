package fr.mod.luvastv.init;

import cpw.mods.fml.common.registry.GameRegistry;
import fr.mod.luvastv.LuvasMod;
import fr.mod.luvastv.Reference;
import fr.mod.luvastv.blocks.BlockBasic;
import fr.mod.luvastv.blocks.Blueberry;
import fr.mod.luvastv.blocks.CherryWood;
import fr.mod.luvastv.blocks.Fence;
import fr.mod.luvastv.blocks.LightBlock;
import fr.mod.luvastv.blocks.Strawberry;
import net.minecraftforge.common.util.EnumHelper;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;

public class BlockMod {

	public static Block luvasite_ore, luvasite_block, rubis_ore, rubis_block, saphir_ore, saphir_block, renforced_obsidian, crate, cherrywood, lightblock,
	amethyst_ore, amethyst_block, adamantium_ore, adamantium_block, citrine_ore, citrine_block, topaze_ore, topaze_block,
	quartz_fence, birch_fence, dark_oak_fence, spruce_fence, acacia_fence, jungle_fence, glowstone_fence, cherryleaves, strawberry, strawberry1, blueberry_bush, blueberry_bush_1	;
	

	
	
	
	;
	
	public static void blocks() {
		
		
		blueberry_bush = new Blueberry().setHardness(1).setBlockName("blueberry_bush").setStepSound(Block.soundTypeGrass).setBlockTextureName(Reference.MOD_ID + ":blueberry_bush").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerBlock(blueberry_bush, blueberry_bush.getUnlocalizedName().substring(5));
		
		blueberry_bush_1 = new Blueberry().setHardness(1).setBlockName("blueberry_bush_1").setStepSound(Block.soundTypeGrass).setBlockTextureName(Reference.MOD_ID + ":blueberry_bush_1").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerBlock(blueberry_bush_1, blueberry_bush_1.getUnlocalizedName().substring(5));
		
		
		
		strawberry = new Strawberry().setHardness(0).setBlockName("strawberry").setStepSound(Block.soundTypeGrass).setBlockTextureName(Reference.MOD_ID + ":strawberry").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerBlock(strawberry, strawberry.getUnlocalizedName().substring(5));
		
		strawberry1 = new Strawberry().setHardness(0).setBlockName("strawberry1").setStepSound(Block.soundTypeGrass).setBlockTextureName(Reference.MOD_ID + ":strawberry1").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerBlock(strawberry1, strawberry1.getUnlocalizedName().substring(5));
		
		
		
		glowstone_fence = new Fence("glowstone", Material.rock).setBlockName("glowstone_fence").setHardness(3).setStepSound(Block.soundTypeGlass).setCreativeTab(CreativeTabs.tabDecorations);
		GameRegistry.registerBlock(glowstone_fence, glowstone_fence.getUnlocalizedName().substring(5));
		
		dark_oak_fence = new Fence("planks_big_oak", Material.wood).setBlockName("dark_oak_fence").setHardness(3).setStepSound(Block.soundTypeWood).setCreativeTab(CreativeTabs.tabDecorations);
		GameRegistry.registerBlock(dark_oak_fence, dark_oak_fence.getUnlocalizedName().substring(5));
		birch_fence = new Fence("planks_birch", Material.wood).setBlockName("birch_fence").setHardness(3).setStepSound(Block.soundTypeWood).setCreativeTab(CreativeTabs.tabDecorations);
		GameRegistry.registerBlock(birch_fence, birch_fence.getUnlocalizedName().substring(5));
		spruce_fence = new Fence("planks_spruce", Material.wood).setBlockName("spruce_fence").setHardness(3).setStepSound(Block.soundTypeWood).setCreativeTab(CreativeTabs.tabDecorations);
		GameRegistry.registerBlock(spruce_fence, spruce_fence.getUnlocalizedName().substring(5));
		acacia_fence = new Fence("planks_acacia", Material.wood).setBlockName("acacia_fence").setHardness(3).setStepSound(Block.soundTypeWood).setCreativeTab(CreativeTabs.tabDecorations);
		GameRegistry.registerBlock(acacia_fence, acacia_fence.getUnlocalizedName().substring(5));
		jungle_fence = new Fence("planks_jungle", Material.wood).setBlockName("jungle_fence").setHardness(3).setStepSound(Block.soundTypeWood).setCreativeTab(CreativeTabs.tabDecorations);
		GameRegistry.registerBlock(jungle_fence, jungle_fence.getUnlocalizedName().substring(5));
		
		
		quartz_fence = new Fence("quartz_block_top", Material.rock).setBlockName("quartz_fence").setHardness(3).setBlockTextureName("quartz").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerBlock(quartz_fence, quartz_fence.getUnlocalizedName().substring(5));

		
		cherrywood = new CherryWood().setHardness(0).setBlockName("cherrywood").setStepSound(Block.soundTypeGrass).setBlockTextureName(Reference.MOD_ID + ":cherrywood").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerBlock(cherrywood, cherrywood.getUnlocalizedName().substring(5));
		
		cherryleaves = new CherryWood().setHardness(0).setBlockName("cherryleaves").setStepSound(Block.soundTypeGrass).setBlockTextureName(Reference.MOD_ID + ":cherryleaves").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerBlock(cherryleaves, cherryleaves.getUnlocalizedName().substring(5));
		
		

		lightblock = new LightBlock(Material.rock).setHardness(3).setLightLevel(1.0F).setBlockTextureName(Reference.MOD_ID + ":lightblock").setBlockName("lightblock").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerBlock(lightblock, lightblock.getUnlocalizedName().substring(5));
		luvasite_ore = new BlockBasic(Material.rock).setHardness(3).setBlockName("luvasite_ore").setBlockTextureName(Reference.MOD_ID + ":luvasite_ore").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerBlock(luvasite_ore, luvasite_ore.getUnlocalizedName().substring(5));
		luvasite_block = new BlockBasic(Material.rock).setHardness(3).setBlockName("luvasite_block").setBlockTextureName(Reference.MOD_ID + ":luvasite_block").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerBlock(luvasite_block, luvasite_block.getUnlocalizedName().substring(5));
		rubis_ore = new BlockBasic(Material.rock).setHardness(3).setBlockName("rubis_ore").setBlockTextureName(Reference.MOD_ID + ":rubis_ore").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerBlock(rubis_ore, rubis_ore.getUnlocalizedName().substring(5));
		rubis_block = new BlockBasic(Material.rock).setHardness(3).setBlockName("rubis_block").setBlockTextureName(Reference.MOD_ID + ":rubis_block").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerBlock(rubis_block, rubis_block.getUnlocalizedName().substring(5));
		saphir_ore = new BlockBasic(Material.rock).setHardness(3).setBlockName("saphir_ore").setBlockTextureName(Reference.MOD_ID + ":saphir_ore").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerBlock(saphir_ore, saphir_ore.getUnlocalizedName().substring(5));
		saphir_block = new BlockBasic(Material.rock).setHardness(3).setBlockName("saphir_block").setBlockTextureName(Reference.MOD_ID + ":saphir_block").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerBlock(saphir_block, saphir_block.getUnlocalizedName().substring(5));
		renforced_obsidian = new BlockBasic(Material.rock).setHardness(3).setBlockName("renforced_obsidian").setBlockTextureName(Reference.MOD_ID + ":renforced_obsidian").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerBlock(renforced_obsidian, renforced_obsidian.getUnlocalizedName().substring(5));
		amethyst_ore = new BlockBasic(Material.rock).setHardness(3).setBlockName("amethyst_ore").setBlockTextureName(Reference.MOD_ID + ":amethyst_ore").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerBlock(amethyst_ore, amethyst_ore.getUnlocalizedName().substring(5));
		amethyst_block = new BlockBasic(Material.rock).setHardness(3).setBlockName("amethyst_block").setBlockTextureName(Reference.MOD_ID + ":amethyst_block").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerBlock(amethyst_block, amethyst_block.getUnlocalizedName().substring(5));
		adamantium_ore = new BlockBasic(Material.rock).setHardness(3).setBlockName("adamantium_ore").setBlockTextureName(Reference.MOD_ID + ":adamantium_ore").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerBlock(adamantium_ore, adamantium_ore.getUnlocalizedName().substring(5));
		adamantium_block = new BlockBasic(Material.rock).setHardness(3).setBlockName("adamantium_block").setBlockTextureName(Reference.MOD_ID + ":adamantium_block").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerBlock(adamantium_block, adamantium_block.getUnlocalizedName().substring(5));
		citrine_ore = new BlockBasic(Material.rock).setHardness(3).setBlockName("citrine_ore").setBlockTextureName(Reference.MOD_ID + ":citrine_ore").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerBlock(citrine_ore, citrine_ore.getUnlocalizedName().substring(5));
		citrine_block = new BlockBasic(Material.rock).setHardness(3).setBlockName("citrine_block").setBlockTextureName(Reference.MOD_ID + ":citrine_block").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerBlock(citrine_block, citrine_block.getUnlocalizedName().substring(5));
		topaze_ore = new BlockBasic(Material.rock).setHardness(3).setBlockName("topaze_ore").setBlockTextureName(Reference.MOD_ID + ":topaze_ore").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerBlock(topaze_ore, topaze_ore.getUnlocalizedName().substring(5));
		topaze_block = new BlockBasic(Material.rock).setHardness(3).setBlockName("topaze_block").setBlockTextureName(Reference.MOD_ID + ":topaze_block").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerBlock(topaze_block, topaze_block.getUnlocalizedName().substring(5));
		
	   
		
	}
}
