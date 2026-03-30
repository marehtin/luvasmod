package fr.mod.luvastv.init;

import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public class CraftMod {

	public static void craft() {
		
		
		
	  /*  GameRegistry.addShapedRecipe(new ItemStack (ItemMod.thaylium, 1), new Object[] {"###"  ,"###" ,"###", '#', ItemMod.renforced_luvasite});
	    GameRegistry.addShapedRecipe(new ItemStack (ItemMod.renforced_luvasite, 1), new Object[] {"###"  ,"###" ,"###", '#', BlockMod.luvasite_block});
	  //  GameRegistry.addShapedRecipe(new ItemStack(ItemMod.luvasite, 1), new Object[] {"###", "###", "###", '#', ItemMod.renforced_luvasite});
	    GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.luvasite, 9), new Object[] {BlockMod.luvasite_block});
	    GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.adamantium, 9), new Object[] {BlockMod.adamantium_block});
	    GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.topaze, 9), new Object[] {BlockMod.topaze_block});
	    GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.rubis, 9), new Object[] {BlockMod.rubis_block});
	    GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.saphir, 9), new Object[] {BlockMod.saphir_block});
	    GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.amethyst, 9), new Object[] {BlockMod.amethyst_block});
	    GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.citrine_pure, 9), new Object[] {BlockMod.citrine_block});
	    GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.obsidian_ingot, 9), new Object[] {BlockMod.renforced_obsidian});

	 //   GameRegistry.addShapedRecipe(new ItemStack(BlockMod.luvasite_block, 1), new Object[] {"###", "###", "###", Character.valueOf('#'), ItemMod.luvasite});
		
		*/
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
		GameRegistry.addShapelessRecipe(new ItemStack(BlockMod.dark_oak_fence, 1), new Object[] { Blocks.fence});
		GameRegistry.addShapelessRecipe(new ItemStack(BlockMod.birch_fence, 1), new Object[] { BlockMod.dark_oak_fence});
		GameRegistry.addShapelessRecipe(new ItemStack(BlockMod.jungle_fence, 1), new Object[] { BlockMod.birch_fence});
		GameRegistry.addShapelessRecipe(new ItemStack(BlockMod.spruce_fence, 1), new Object[] { BlockMod.jungle_fence});
		GameRegistry.addShapelessRecipe(new ItemStack(BlockMod.acacia_fence, 1), new Object[] { BlockMod.spruce_fence});
		GameRegistry.addShapelessRecipe(new ItemStack(Blocks.fence, 1), new Object[] { BlockMod.acacia_fence});

		
		
		GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.cherryseed, 4), new Object[] { ItemMod.cherry });
		GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.strawberry_seed, 4), new Object[] { ItemMod.fraise });
		GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.blueberry_seed, 4), new Object[] { ItemMod.blueberry });
		GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.strawberry_seed, 1), new Object[] { ItemMod.rubis, Items.wheat_seeds });
		GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.blueberry_seed, 1), new Object[] { ItemMod.saphir, Items.wheat_seeds });
		
		GameRegistry.addShapedRecipe(new ItemStack(ItemMod.god_staff, 1), new Object[] { "RAS", "L#L", "CGT", '#', ItemMod.god_staff_empty, Character.valueOf('G'), BlockMod.adamantium_block, Character.valueOf('A'), BlockMod.amethyst_block, Character.valueOf('R'), BlockMod.rubis_block, Character.valueOf('S'), BlockMod.saphir_block, Character.valueOf('L'), BlockMod.luvasite_block, Character.valueOf('C'), BlockMod.citrine_block, Character.valueOf('T'), BlockMod.topaze_block});

		GameRegistry.addShapedRecipe(new ItemStack(ItemMod.god_staff_empty, 1), new Object[] { "  #", " # ", "#  ", '#', ItemMod.thaylium});
		GameRegistry.addShapedRecipe(new ItemStack(ItemMod.god_staff_empty, 1), new Object[] { "#  ", " # ", "  #", '#', ItemMod.thaylium});
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.renforced_luvasite, 1), new Object[] { "###", "###", "###", '#', BlockMod.luvasite_block});
	   
	    
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.wings, 1), new Object[] { "W W", "#B#", "###", '#', ItemMod.luvasite, 'B', BlockMod.luvasite_block, Character.valueOf('W'), Items.feather });

	        GameRegistry.addShapedRecipe(new ItemStack(ItemMod.magma_bucket, 1), new Object[] { "###", "#L#", "###", '#', BlockMod.renforced_obsidian, Character.valueOf('L'), Items.lava_bucket });	    
	    GameRegistry.addSmelting(ItemMod.magma_bucket, new ItemStack(ItemMod.magma_compressed, 1), 5.0F);
	    
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.thaylium, 4), new Object[] { "###", "OLO", "###", '#', ItemMod.luvasite, Character.valueOf('O'), ItemMod.renforced_luvasite, Character.valueOf('L'), ItemMod.magma_compressed });
		
		GameRegistry.addShapedRecipe(new ItemStack(BlockMod.glowstone_fence, 3), new Object[] { "###", "###", "   ", '#', Blocks.glowstone});
		
		 GameRegistry.addShapedRecipe(new ItemStack(BlockMod.quartz_fence, 3), new Object[] { "###", "###", "   ", '#', Blocks.quartz_block});
		GameRegistry.addShapedRecipe(new ItemStack(BlockMod.glowstone_fence, 3), new Object[] { "   ", "###", "###", '#', Blocks.glowstone});
		 GameRegistry.addShapedRecipe(new ItemStack(BlockMod.quartz_fence, 3), new Object[] { "   ", "###", "###", '#', Blocks.quartz_block});
		
		
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.luvasite, 1), new Object[] { "## ", "## ", "   ", '#', ItemMod.luvasite_fragment});
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.luvasite, 1), new Object[] { " ##", " ##", "   ", '#', ItemMod.luvasite_fragment});
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.luvasite, 1), new Object[] { "   ", " ##", " ##", '#', ItemMod.luvasite_fragment});
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.luvasite, 1), new Object[] { "   ", "## ", "## ", '#', ItemMod.luvasite_fragment});
		
		GameRegistry.addShapelessRecipe(new ItemStack(BlockMod.lightblock, 1), new Object[] { Blocks.glowstone});
		GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.amethyst, 9), new Object[] { BlockMod.amethyst_block });
		GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.topaze, 9), new Object[] { BlockMod.topaze_block });
		
		GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.citrine_pure, 9), new Object[] { BlockMod.citrine_block });
		GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.adamantium, 9), new Object[] { BlockMod.adamantium_block });
		GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.luvasite, 9), new Object[] { BlockMod.luvasite_block });
		GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.rubis, 9), new Object[] { BlockMod.rubis_block });
		GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.saphir, 9), new Object[] { BlockMod.saphir_block });
		GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.obsidian_ingot, 9), new Object[] { BlockMod.renforced_obsidian });

		 GameRegistry.addShapedRecipe(new ItemStack(BlockMod.topaze_block, 1), new Object[] { "###", "###", "###", '#', ItemMod.topaze });
		 GameRegistry.addShapedRecipe(new ItemStack(BlockMod.adamantium_block, 1), new Object[] { "###", "###", "###", '#', ItemMod.adamantium });
		 GameRegistry.addShapedRecipe(new ItemStack(BlockMod.citrine_block, 1), new Object[] { "###", "###", "###", '#', ItemMod.citrine_pure });
		 GameRegistry.addShapedRecipe(new ItemStack(BlockMod.amethyst_block, 1), new Object[] { "###", "###", "###", '#', ItemMod.amethyst });
	    GameRegistry.addShapedRecipe(new ItemStack(BlockMod.luvasite_block, 1), new Object[] { "###", "###", "###", '#', ItemMod.luvasite });
	    GameRegistry.addShapedRecipe(new ItemStack(BlockMod.rubis_block, 1), new Object[] { "###", "###", "###", '#', ItemMod.rubis });
	    GameRegistry.addShapedRecipe(new ItemStack(BlockMod.saphir_block, 1), new Object[] { "###", "###", "###", '#', ItemMod.saphir });
	    GameRegistry.addShapedRecipe(new ItemStack(BlockMod.renforced_obsidian, 1), new Object[] { "###", "###", "###", '#', ItemMod.obsidian_ingot });


	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.adamantium_sword, 1), new Object[] { " # ", " # ", " B ", '#', ItemMod.adamantium , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.citrine_sword, 1), new Object[] { " # ", " # ", " B ", '#', ItemMod.citrine_pure , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.amethyst_sword, 1), new Object[] { " # ", " # ", " B ", '#', ItemMod.amethyst , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.topaze_sword, 1), new Object[] { " # ", " # ", " B ", '#', ItemMod.topaze , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.thaylium_sword, 1), new Object[] { " # ", " # ", " B ", '#', ItemMod.thaylium , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.luvasite_sword, 1), new Object[] { " # ", " # ", " B ", '#', ItemMod.luvasite , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.rubis_sword, 1), new Object[] { " # ", " # ", " B ", '#', ItemMod.rubis , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.saphir_sword, 1), new Object[] { " # ", " # ", " B ", '#', ItemMod.saphir , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.obsidian_sword, 1), new Object[] { " # ", " # ", " B ", '#', BlockMod.renforced_obsidian , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.topaze_sword, 1), new Object[] { " # ", " # ", " B ", '#', ItemMod.topaze , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.emerald_sword, 1), new Object[] { " # ", " # ", " B ", '#', Items.emerald , 'B', Items.stick });

	    
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.adamantium_shovel, 1), new Object[] { " # ", " B ", " B ", '#', ItemMod.adamantium , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.citrine_shovel, 1), new Object[] { " # ", " B ", " B ", '#', ItemMod.citrine_pure , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.amethyst_shovel, 1), new Object[] { " # ", " B ", " B ", '#', ItemMod.amethyst , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.topaze_shovel, 1), new Object[] { " # ", " B ", " B ", '#', ItemMod.topaze , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.thaylium_shovel, 1), new Object[] { " # ", " B ", " B ", '#', ItemMod.thaylium , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.luvasite_shovel, 1), new Object[] { " # ", " B ", " B ", '#', ItemMod.luvasite , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.rubis_shovel, 1), new Object[] { " # ", " B ", " B ", '#', ItemMod.rubis , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.saphir_shovel, 1), new Object[] { " # ", " B ", " B ", '#', ItemMod.saphir , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.obsidian_shovel, 1), new Object[] { " # ", " B ", " B ", '#', BlockMod.renforced_obsidian , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.topaze_shovel, 1), new Object[] { " # ", " B ", " B ", '#', ItemMod.topaze , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.emerald_shovel, 1), new Object[] { " # ", " B ", " B ", '#', Items.emerald , 'B', Items.stick });

	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.thaylium_hammer, 1), new Object[] { "###", "#B#", " B ", '#', ItemMod.thaylium , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.luvasite_multitool, 1), new Object[] { "###", "#B#", " B ", '#', ItemMod.luvasite , 'B', Items.stick });

	    
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.adamantium_pickaxe, 1), new Object[] { "###", " B ", " B ", '#', ItemMod.adamantium , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.citrine_pickaxe, 1), new Object[] { "###", " B ", " B ", '#', ItemMod.citrine_pure , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.amethyst_pickaxe, 1), new Object[] { "###", " B ", " B ", '#', ItemMod.amethyst , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.topaze_pickaxe, 1), new Object[] { "###", " B ", " B ", '#', ItemMod.topaze , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.thaylium_pickaxe, 1), new Object[] { "###", " B ", " B ", '#', ItemMod.thaylium , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.luvasite_pickaxe, 1), new Object[] { "###", " B ", " B ", '#', ItemMod.luvasite , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.rubis_pickaxe, 1), new Object[] { "###", " B ", " B ", '#', ItemMod.rubis , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.saphir_pickaxe, 1), new Object[] { "###", " B ", " B ", '#', ItemMod.saphir , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.obsidian_pickaxe, 1), new Object[] { "###", " B ", " B ", '#', BlockMod.renforced_obsidian , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.topaze_pickaxe, 1), new Object[] { "###", " B ", " B ", '#', ItemMod.topaze , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.emerald_pickaxe, 1), new Object[] { "###", " B ", " B ", '#', Items.emerald, 'B', Items.stick });

	    
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.adamantium_axe, 1), new Object[] { "## ", "#B ", " B ", '#', ItemMod.adamantium , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.citrine_axe, 1), new Object[] { "## ", "#B ", " B ", '#', ItemMod.citrine_pure , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.amethyst_axe, 1), new Object[] { "## ", "#B ", " B ", '#', ItemMod.amethyst , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.topaze_axe, 1), new Object[] { "## ", "#B ", " B ", '#', ItemMod.topaze , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.thaylium_axe, 1), new Object[] { "## ", "#B ", " B ", '#', ItemMod.thaylium , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.luvasite_axe, 1), new Object[] { "## ", "#B ", " B ", '#', ItemMod.luvasite , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.rubis_axe, 1), new Object[] { "## ", "#B ", " B ", '#', ItemMod.rubis , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.saphir_axe, 1), new Object[] { "## ", "#B ", " B ", '#', ItemMod.saphir , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.obsidian_axe, 1), new Object[] { "## ", "#B ", " B ", '#', BlockMod.renforced_obsidian , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.topaze_axe, 1), new Object[] { "## ", "#B ", " B ", '#', ItemMod.topaze , 'B', Items.stick });

	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.emerald_axe, 1), new Object[] { "## ", "#B ", " B ", '#', Items.emerald , 'B', Items.stick });

	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.emerald_axe, 1), new Object[] { " ##", " B#", " B ", '#', Items.emerald , 'B', Items.stick });
	    
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.adamantium_axe, 1), new Object[] { " ##", " B#", " B ", '#', ItemMod.adamantium , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.citrine_axe, 1), new Object[] { " ##", " B#", " B ", '#', ItemMod.citrine_pure , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.amethyst_axe, 1), new Object[] { " ##", " B#", " B ", '#', ItemMod.amethyst , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.topaze_axe, 1), new Object[] { " ##", " B#", " B ", '#', ItemMod.topaze , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.thaylium_axe, 1), new Object[] { " ##", " B#", " B ", '#', ItemMod.thaylium , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.luvasite_axe, 1), new Object[] { " ##", " B#", " B ", '#', ItemMod.luvasite , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.rubis_axe, 1), new Object[] { " ##", " B#", " B ", '#', ItemMod.rubis , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.saphir_axe, 1), new Object[] { " ##", " B#", " B ", '#', ItemMod.saphir , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.obsidian_axe, 1), new Object[] { " ##", " B#", " B ", '#', BlockMod.renforced_obsidian , 'B', Items.stick });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.topaze_axe, 1), new Object[] { " ##", " B#", " B ", '#', ItemMod.topaze , 'B', Items.stick });

	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.emerald_helmet, 1), new Object[] { "###", "# #", "   ", '#', Items.emerald });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.emerald_chestplate, 1), new Object[] { "# #", "###", "###", '#', Items.emerald });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.emerald_leggings, 1), new Object[] { "###", "# #", "# #", '#', Items.emerald });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.emerald_boots, 1), new Object[] { "   ", "# #", "# #", '#', Items.emerald });
	    

	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.topaze_helmet, 1), new Object[] { "###", "# #", "   ", '#', ItemMod.topaze });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.topaze_chestplate, 1), new Object[] { "# #", "###", "###", '#', ItemMod.topaze });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.topaze_leggings, 1), new Object[] { "###", "# #", "# #", '#', ItemMod.topaze });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.topaze_boots, 1), new Object[] { "   ", "# #", "# #", '#', ItemMod.topaze });
	    
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.adamantium_helmet, 1), new Object[] { "###", "# #", "   ", '#', ItemMod.adamantium });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.adamantium_chestplate, 1), new Object[] { "# #", "###", "###", '#', ItemMod.adamantium });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.adamantium_leggings, 1), new Object[] { "###", "# #", "# #", '#', ItemMod.adamantium });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.adamantium_boots, 1), new Object[] { "   ", "# #", "# #", '#', ItemMod.adamantium });
	    
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.citrine_helmet, 1), new Object[] { "###", "# #", "   ", '#', ItemMod.citrine_pure });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.citrine_chestplate, 1), new Object[] { "# #", "###", "###", '#', ItemMod.citrine_pure });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.citrine_leggings, 1), new Object[] { "###", "# #", "# #", '#', ItemMod.citrine_pure });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.citrine_boots, 1), new Object[] { "   ", "# #", "# #", '#', ItemMod.citrine_pure });
	    
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.amethyst_helmet, 1), new Object[] { "###", "# #", "   ", '#', ItemMod.amethyst });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.amethyst_chestplate, 1), new Object[] { "# #", "###", "###", '#', ItemMod.amethyst });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.amethyst_leggings, 1), new Object[] { "###", "# #", "# #", '#', ItemMod.amethyst });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.amethyst_boots, 1), new Object[] { "   ", "# #", "# #", '#', ItemMod.amethyst });
	    
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.topaze_helmet, 1), new Object[] { "###", "# #", "   ", '#', ItemMod.topaze });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.topaze_chestplate, 1), new Object[] { "# #", "###", "###", '#', ItemMod.topaze });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.topaze_leggings, 1), new Object[] { "###", "# #", "# #", '#', ItemMod.topaze });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.topaze_boots, 1), new Object[] { "   ", "# #", "# #", '#', ItemMod.topaze });

	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.thaylium_helmet, 1), new Object[] { "###", "# #", "   ", '#', ItemMod.thaylium });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.thaylium_chestplate, 1), new Object[] { "# #", "###", "###", '#', ItemMod.thaylium });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.thaylium_leggings, 1), new Object[] { "###", "# #", "# #", '#', ItemMod.thaylium });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.thaylium_boots, 1), new Object[] { "   ", "# #", "# #", '#', ItemMod.thaylium });
	    
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.luvasite_helmet, 1), new Object[] { "###", "# #", "   ", '#', ItemMod.luvasite });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.luvasite_chestplate, 1), new Object[] { "# #", "###", "###", '#', ItemMod.luvasite });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.luvasite_leggings, 1), new Object[] { "###", "# #", "# #", '#', ItemMod.luvasite });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.luvasite_boots, 1), new Object[] { "   ", "# #", "# #", '#', ItemMod.luvasite });
	    
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.rubis_helmet, 1), new Object[] { "###", "# #", "   ", '#', ItemMod.rubis });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.rubis_chestplate, 1), new Object[] { "# #", "###", "###", '#', ItemMod.rubis });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.rubis_leggings, 1), new Object[] { "###", "# #", "# #", '#', ItemMod.rubis });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.rubis_boots, 1), new Object[] { "   ", "# #", "# #", '#', ItemMod.rubis });
	    
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.saphir_helmet, 1), new Object[] { "###", "# #", "   ", '#', ItemMod.saphir });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.saphir_chestplate, 1), new Object[] { "# #", "###", "###", '#', ItemMod.saphir });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.saphir_leggings, 1), new Object[] { "###", "# #", "# #", '#', ItemMod.saphir });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.saphir_boots, 1), new Object[] { "   ", "# #", "# #", '#', ItemMod.saphir });
	    
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.obsidian_helmet, 1), new Object[] { "###", "# #", "   ", '#', BlockMod.renforced_obsidian });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.obsidian_chestplate, 1), new Object[] { "# #", "###", "###", '#', BlockMod.renforced_obsidian });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.obsidian_leggings, 1), new Object[] { "###", "# #", "# #", '#', BlockMod.renforced_obsidian });
	    GameRegistry.addShapedRecipe(new ItemStack(ItemMod.obsidian_boots, 1), new Object[] { "   ", "# #", "# #", '#', BlockMod.renforced_obsidian });
	    
		
		
		
	}
	
}
