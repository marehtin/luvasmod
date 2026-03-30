/*package fr.mod.luvastv.init;

import cpw.mods.fml.common.registry.GameRegistry;
import fr.mod.luvastv.LuvasMod;
import fr.mod.luvastv.Reference;
import fr.mod.luvastv.items.Armor;
import fr.mod.luvastv.items.Axe;
import fr.mod.luvastv.items.Multitool;
import fr.mod.luvastv.items.Pickaxe;
import fr.mod.luvastv.items.Seed;
import fr.mod.luvastv.items.Shovel;
import fr.mod.luvastv.items.Staff;
import fr.mod.luvastv.items.Sword;
import fr.mod.luvastv.items.ThayliumHammer;
import fr.mod.luvastv.items.Wings;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.item.ItemArmor.ArmorMaterial;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemSeedFood;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.util.EnumHelper;

public class gItemMod {

	public static Item.ToolMaterial thayliumT = EnumHelper.addToolMaterial("Thaylium", 5, 10000, 100, 96, 100);
	public static ArmorMaterial thayliumA = EnumHelper.addArmorMaterial("Thaylium", 10000, new int[] { 50, 100, 80, 30 }, 100);
	public static Item.ToolMaterial luvasiteT = EnumHelper.addToolMaterial("Luvasite", 5, 5000, 45, 26, 100);
	public static ArmorMaterial luvasiteA = EnumHelper.addArmorMaterial("Luvasite", 5000, new int[] {14 , 24, 20, 12 }, 100);
	public static Item.ToolMaterial adamantiumT = EnumHelper.addToolMaterial("Adamantium", 5, 5000, 40, 24, 100);
	public static ArmorMaterial adamantiumA = EnumHelper.addArmorMaterial("Adamantium", 5000, new int[] {12 , 22, 18, 10 }, 100);
	public static Item.ToolMaterial topazeT = EnumHelper.addToolMaterial("Topaze", 5, 5000, 35, 22, 100);
	public static ArmorMaterial topazeA = EnumHelper.addArmorMaterial("Topaze", 5000, new int[] {10 , 20, 16, 10 }, 100);
	public static Item.ToolMaterial rubisT = EnumHelper.addToolMaterial("Rubis", 5, 4000, 25, 17, 100);
	public static ArmorMaterial rubisA = EnumHelper.addArmorMaterial("Rubis", 4000, new int[] { 8, 18, 13, 6 }, 100);
	public static Item.ToolMaterial saphirT = EnumHelper.addToolMaterial("Saphir", 5, 3000, 20, 12, 100);
	public static ArmorMaterial saphirA = EnumHelper.addArmorMaterial("Saphir", 3000, new int[] { 7, 15, 12, 5 }, 100);
	public static Item.ToolMaterial citrineT = EnumHelper.addToolMaterial("Citrine", 5, 2500, 15, 9, 100);
	public static ArmorMaterial citrineA = EnumHelper.addArmorMaterial("Citrine", 2500, new int[] { 6, 12, 10, 4 }, 100);
	public static Item.ToolMaterial obsidianT = EnumHelper.addToolMaterial("Obsidian", 5, 2000, 12, 7, 100);
	public static ArmorMaterial obsidianA = EnumHelper.addArmorMaterial("Obsidian", 2000, new int[] { 4, 10, 8, 3 }, 100);
	public static Item.ToolMaterial amethystT = EnumHelper.addToolMaterial("Amethyst", 5, 2000, 10, 6, 100);
	public static ArmorMaterial amethystA = EnumHelper.addArmorMaterial("Amethyst", 2000, new int[] { 4, 8, 6, 3 }, 100);
	
	
	
	
	
	
	public static Item amethyst, obsidian_ingot, citrine_brute, citrine_pure, saphir, rubis, topaze, adamantium, luvasite_fragment, luvasite, thaylium,
	thaylium_sword, thaylium_pickaxe, thaylium_axe, thaylium_shovel, thaylium_helmet, thaylium_chestplate, thaylium_leggings, thaylium_boots,
	luvasite_sword, luvasite_pickaxe, luvasite_axe, luvasite_shovel, luvasite_helmet, luvasite_chestplate, luvasite_leggings, luvasite_boots,
	rubis_sword, rubis_pickaxe, rubis_axe, rubis_shovel, rubis_helmet, rubis_chestplate, rubis_leggings, rubis_boots,
	saphir_sword, saphir_pickaxe, saphir_axe, saphir_shovel, saphir_helmet, saphir_chestplate, saphir_leggings,saphir_boots,
	obsidian_helmet, obsidian_chestplate, obsidian_leggings, obsidian_boots, obsidian_sword, obsidian_pickaxe, obsidian_axe, obsidian_shovel,
	magma_bucket, magma_compressed, renforced_luvasite, amethyst_helmet, amethyst_chestplate, amethyst_leggings, amethyst_boots, amethyst_sword, amethyst_pickaxe,
	amethyst_axe, amethyst_shovel, 
	citrine_helmet, citrine_chestplate, citrine_leggings, citrine_boots, citrine_sword, citrine_pickaxe, citrine_axe, citrine_shovel,
	emerald_helmet, emerald_chestplate, emerald_leggings, emerald_boots, emerald_sword, emerald_pickaxe, emerald_axe, emerald_shovel,
	topaze_helmet, topaze_chestplate, topaze_leggings, topaze_boots, topaze_sword, topaze_pickaxe, topaze_axe, topaze_shovel,
	adamantium_helmet, adamantium_chestplate, adamantium_leggings, adamantium_boots, adamantium_sword, adamantium_pickaxe, adamantium_axe, adamantium_shovel,
	fraise, strawberry_seed, thaylium_hammer, god_staff, god_staff_empty, cherryseed, blueberry, blueberry_seed, wings, luvasite_multitool;
	
	
	public static Item deltanium, tungstene, iridium;

	
	public static Item cherry;
	
	
	public static void init() {

		
		
		
		
		thaylium = new Item().setUnlocalizedName("thaylium").setTextureName(Reference.MOD_ID + ":thaylium").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(thaylium, "thaylium");
		
		luvasite = new Item().setUnlocalizedName("luvasite").setTextureName(Reference.MOD_ID + ":luvasite").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(luvasite, "luvasite");
		
		luvasite_fragment = new Item().setUnlocalizedName("luvasite_fragment").setTextureName(Reference.MOD_ID + ":luvasite_fragment").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(luvasite_fragment, "luvasite_fragment");
		GameRegistry.addSmelting(BlockMod.luvasite_ore, new ItemStack(luvasite_fragment, 2), 5.0F);
		
		rubis = new Item().setUnlocalizedName("rubis").setTextureName(Reference.MOD_ID + ":rubis").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(rubis, "rubis");
		GameRegistry.addSmelting(BlockMod.rubis_ore, new ItemStack(rubis, 1), 5.0F);
		
		saphir = new Item().setUnlocalizedName("saphir").setTextureName(Reference.MOD_ID + ":saphir").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(saphir, "saphir");
		GameRegistry.addSmelting(BlockMod.saphir_ore, new ItemStack(saphir, 1), 5.0F);
		
		obsidian_ingot = new Item().setUnlocalizedName("obsidian_ingot").setTextureName(Reference.MOD_ID + ":obsidian_ingot").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(obsidian_ingot, "obsidian_ingot");
		GameRegistry.addSmelting(Blocks.obsidian, new ItemStack(obsidian_ingot, 1), 5.0F);
		
		amethyst = new Item().setUnlocalizedName("amethyst").setTextureName(Reference.MOD_ID + ":amethyst").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(amethyst, "amethyst");
		GameRegistry.addSmelting(BlockMod.amethyst_ore, new ItemStack(amethyst, 1), 5.0F);
		citrine_brute = new Item().setUnlocalizedName("citrine_brute").setTextureName(Reference.MOD_ID + ":citrine_brute").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(citrine_brute, "citrine_brute");
		GameRegistry.addSmelting(BlockMod.citrine_ore, new ItemStack(citrine_brute, 1), 5.0F);
		citrine_pure = new Item().setUnlocalizedName("citrine_pure").setTextureName(Reference.MOD_ID + ":citrine_pure").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(citrine_pure, "citrine_pure");
		adamantium = new Item().setUnlocalizedName("adamantium").setTextureName(Reference.MOD_ID + ":adamantium").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(adamantium, "adamantium");
		GameRegistry.addSmelting(BlockMod.adamantium_ore, new ItemStack(adamantium, 1), 5.0F);
		topaze = new Item().setUnlocalizedName("topaze").setTextureName(Reference.MOD_ID + ":topaze").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(topaze, "topaze");
		
		
		
		
		wings = new Wings().setCreativeTab(LuvasMod.tabLUV).setUnlocalizedName("wings").setTextureName(Reference.MOD_ID + ":wings");
		GameRegistry.registerItem(wings, "wings");
		
		god_staff = new Staff().setUnlocalizedName("god_staff").setTextureName(Reference.MOD_ID + ":god_staff");
		GameRegistry.registerItem(god_staff, "god_staff");
		god_staff_empty = new Item().setCreativeTab(LuvasMod.tabLUV).setUnlocalizedName("god_staff_empty").setTextureName(Reference.MOD_ID + ":god_staff_empty");
		GameRegistry.registerItem(god_staff_empty, "god_staff_empty");
		thaylium_hammer = new ThayliumHammer(thayliumT).setCreativeTab(LuvasMod.tabLUV).setUnlocalizedName("thaylium_hammer").setTextureName(Reference.MOD_ID + ":thaylium_hammer");
		GameRegistry.registerItem(thaylium_hammer, "thaylium_hammer");

		
		fraise = new ItemFood(10, false).setUnlocalizedName("fraise").setTextureName(Reference.MOD_ID + ":fraise").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(fraise, "fraise");
		
		strawberry_seed = new Seed(0.6F, BlockMod.strawberry, Blocks.farmland).setUnlocalizedName("strawberry_seed").setTextureName(Reference.MOD_ID + ":strawberry_seed").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(strawberry_seed, "strawberry_seed");
		
		
		blueberry = new ItemFood(10, false).setUnlocalizedName("blueberry").setTextureName(Reference.MOD_ID + ":blueberry").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(blueberry, "blueberry");
		
		blueberry_seed = new Seed(0.6F, BlockMod.blueberry_bush, Blocks.farmland).setUnlocalizedName("blueberry_seed").setTextureName(Reference.MOD_ID + ":blueberry_seed").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(blueberry_seed, "blueberry_seed");
		
		
		cherryseed = new Seed(0.6F, BlockMod.cherrywood, Blocks.farmland).setUnlocalizedName("cherryseed").setTextureName(Reference.MOD_ID + ":cherryseed").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(cherryseed, "cherryseed");
		
		amethyst_helmet = new Armor(amethystA, 0).setUnlocalizedName("amethyst_helmet").setTextureName(Reference.MOD_ID + ":amethyst_helmet").setCreativeTab(LuvasMod.tabLUV);
		amethyst_chestplate = new Armor(amethystA, 1).setUnlocalizedName("amethyst_chestplate").setTextureName(Reference.MOD_ID + ":amethyst_chestplate").setCreativeTab(LuvasMod.tabLUV);
		amethyst_leggings = new Armor(amethystA, 2).setUnlocalizedName("amethyst_leggings").setTextureName(Reference.MOD_ID + ":amethyst_leggings").setCreativeTab(LuvasMod.tabLUV);
		amethyst_boots = new Armor(amethystA, 3).setUnlocalizedName("amethyst_boots").setTextureName(Reference.MOD_ID + ":amethyst_boots").setCreativeTab(LuvasMod.tabLUV);
		amethyst_sword = new Sword(amethystT).setUnlocalizedName("amethyst_sword").setTextureName(Reference.MOD_ID + ":amethyst_sword").setCreativeTab(LuvasMod.tabLUV);
		amethyst_pickaxe = new Pickaxe(amethystT).setUnlocalizedName("amethyst_pickaxe").setTextureName(Reference.MOD_ID + ":amethyst_pickaxe").setCreativeTab(LuvasMod.tabLUV);
		amethyst_axe = new Axe(amethystT).setUnlocalizedName("amethyst_axe").setTextureName(Reference.MOD_ID + ":amethyst_axe").setCreativeTab(LuvasMod.tabLUV);
		amethyst_shovel = new Shovel(amethystT).setUnlocalizedName("amethyst_shovel").setTextureName(Reference.MOD_ID + ":amethyst_shovel").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(amethyst_helmet, "amethyst_helmet");
		GameRegistry.registerItem(amethyst_chestplate, "amethyst_chestplate");
		GameRegistry.registerItem(amethyst_leggings, "amethyst_leggings");
		GameRegistry.registerItem(amethyst_boots, "amethyst_boots");
		GameRegistry.registerItem(amethyst_sword, "amethyst_sword");
		GameRegistry.registerItem(amethyst_pickaxe, "amethyst_pickaxe");
		GameRegistry.registerItem(amethyst_axe, "amethyst_axe");
		GameRegistry.registerItem(amethyst_shovel, "amethyst_shovel");
		
		
		luvasite_multitool = new Multitool(luvasiteT).setUnlocalizedName("luvasite_multitool").setTextureName(Reference.MOD_ID + ":luvasite_multitool").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(luvasite_multitool, "luvasite_multitool");

		adamantium_helmet = new Armor(adamantiumA, 0).setUnlocalizedName("adamantium_helmet").setTextureName(Reference.MOD_ID + ":adamantium_helmet").setCreativeTab(LuvasMod.tabLUV);
		adamantium_chestplate = new Armor(adamantiumA, 1).setUnlocalizedName("adamantium_chestplate").setTextureName(Reference.MOD_ID + ":adamantium_chestplate").setCreativeTab(LuvasMod.tabLUV);
		adamantium_leggings = new Armor(adamantiumA, 2).setUnlocalizedName("adamantium_leggings").setTextureName(Reference.MOD_ID + ":adamantium_leggings").setCreativeTab(LuvasMod.tabLUV);
		adamantium_boots = new Armor(adamantiumA, 3).setUnlocalizedName("adamantium_boots").setTextureName(Reference.MOD_ID + ":adamantium_boots").setCreativeTab(LuvasMod.tabLUV);
		adamantium_sword = new Sword(adamantiumT).setUnlocalizedName("adamantium_sword").setTextureName(Reference.MOD_ID + ":adamantium_sword").setCreativeTab(LuvasMod.tabLUV);
		adamantium_pickaxe = new Pickaxe(adamantiumT).setUnlocalizedName("adamantium_pickaxe").setTextureName(Reference.MOD_ID + ":adamantium_pickaxe").setCreativeTab(LuvasMod.tabLUV);
		adamantium_axe = new Axe(adamantiumT).setUnlocalizedName("adamantium_axe").setTextureName(Reference.MOD_ID + ":adamantium_axe").setCreativeTab(LuvasMod.tabLUV);
		adamantium_shovel = new Shovel(adamantiumT).setUnlocalizedName("adamantium_shovel").setTextureName(Reference.MOD_ID + ":adamantium_shovel").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(adamantium_helmet, "adamantium_helmet");
		GameRegistry.registerItem(adamantium_chestplate, "adamantium_chestplate");
		GameRegistry.registerItem(adamantium_leggings, "adamantium_leggings");
		GameRegistry.registerItem(adamantium_boots, "adamantium_boots");
		GameRegistry.registerItem(adamantium_sword, "adamantium_sword");
		GameRegistry.registerItem(adamantium_pickaxe, "adamantium_pickaxe");
		GameRegistry.registerItem(adamantium_axe, "adamantium_axe");
		GameRegistry.registerItem(adamantium_shovel, "adamantium_shovel");
		
		
		topaze_helmet = new Armor(topazeA, 0).setUnlocalizedName("topaze_helmet").setTextureName(Reference.MOD_ID + ":topaze_helmet").setCreativeTab(LuvasMod.tabLUV);
		topaze_chestplate = new Armor(topazeA, 1).setUnlocalizedName("topaze_chestplate").setTextureName(Reference.MOD_ID + ":topaze_chestplate").setCreativeTab(LuvasMod.tabLUV);
		topaze_leggings = new Armor(topazeA, 2).setUnlocalizedName("topaze_leggings").setTextureName(Reference.MOD_ID + ":topaze_leggings").setCreativeTab(LuvasMod.tabLUV);
		topaze_boots = new Armor(topazeA, 3).setUnlocalizedName("topaze_boots").setTextureName(Reference.MOD_ID + ":topaze_boots").setCreativeTab(LuvasMod.tabLUV);
		topaze_sword = new Sword(topazeT).setUnlocalizedName("topaze_sword").setTextureName(Reference.MOD_ID + ":topaze_sword").setCreativeTab(LuvasMod.tabLUV);
		topaze_pickaxe = new Pickaxe(topazeT).setUnlocalizedName("topaze_pickaxe").setTextureName(Reference.MOD_ID + ":topaze_pickaxe").setCreativeTab(LuvasMod.tabLUV);
		topaze_axe = new Axe(topazeT).setUnlocalizedName("topaze_axe").setTextureName(Reference.MOD_ID + ":topaze_axe").setCreativeTab(LuvasMod.tabLUV);
		topaze_shovel = new Shovel(topazeT).setUnlocalizedName("topaze_shovel").setTextureName(Reference.MOD_ID + ":topaze_shovel").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(topaze_helmet, "topaze_helmet");
		GameRegistry.registerItem(topaze_chestplate, "topaze_chestplate");
		GameRegistry.registerItem(topaze_leggings, "topaze_leggings");
		GameRegistry.registerItem(topaze_boots, "topaze_boots");
		GameRegistry.registerItem(topaze_sword, "topaze_sword");
		GameRegistry.registerItem(topaze_pickaxe, "topaze_pickaxe");
		GameRegistry.registerItem(topaze_axe, "topaze_axe");
		GameRegistry.registerItem(topaze_shovel, "topaze_shovel");
		
		
		emerald_helmet = new Armor(ArmorMaterial.DIAMOND, 0).setUnlocalizedName("emerald_helmet").setTextureName(Reference.MOD_ID + ":emerald_helmet").setCreativeTab(LuvasMod.tabLUV);
		emerald_chestplate = new Armor(ArmorMaterial.DIAMOND, 1).setUnlocalizedName("emerald_chestplate").setTextureName(Reference.MOD_ID + ":emerald_chestplate").setCreativeTab(LuvasMod.tabLUV);
		emerald_leggings = new Armor(ArmorMaterial.DIAMOND, 2).setUnlocalizedName("emerald_leggings").setTextureName(Reference.MOD_ID + ":emerald_leggings").setCreativeTab(LuvasMod.tabLUV);
		emerald_boots = new Armor(ArmorMaterial.DIAMOND, 3).setUnlocalizedName("emerald_boots").setTextureName(Reference.MOD_ID + ":emerald_boots").setCreativeTab(LuvasMod.tabLUV);
		emerald_sword = new Sword(ToolMaterial.EMERALD).setUnlocalizedName("emerald_sword").setTextureName(Reference.MOD_ID + ":emerald_sword").setCreativeTab(LuvasMod.tabLUV);
		emerald_pickaxe = new Pickaxe(ToolMaterial.EMERALD).setUnlocalizedName("emerald_pickaxe").setTextureName(Reference.MOD_ID + ":emerald_pickaxe").setCreativeTab(LuvasMod.tabLUV);
		emerald_axe = new Axe(ToolMaterial.EMERALD).setUnlocalizedName("emerald_axe").setTextureName(Reference.MOD_ID + ":emerald_axe").setCreativeTab(LuvasMod.tabLUV);
		emerald_shovel = new Shovel(ToolMaterial.EMERALD).setUnlocalizedName("emerald_shovel").setTextureName(Reference.MOD_ID + ":emerald_shovel").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(emerald_helmet, "emerald_helmet");
		GameRegistry.registerItem(emerald_chestplate, "emerald_chestplate");
		GameRegistry.registerItem(emerald_leggings, "emerald_leggings");
		GameRegistry.registerItem(emerald_boots, "emerald_boots");
		GameRegistry.registerItem(emerald_sword, "emerald_sword");
		GameRegistry.registerItem(emerald_pickaxe, "emerald_pickaxe");
		GameRegistry.registerItem(emerald_axe, "emerald_axe");
		GameRegistry.registerItem(emerald_shovel, "emerald_shovel");
		
		
		
		citrine_helmet = new Armor(citrineA, 0).setUnlocalizedName("citrine_helmet").setTextureName(Reference.MOD_ID + ":citrine_helmet").setCreativeTab(LuvasMod.tabLUV);
		citrine_chestplate = new Armor(citrineA, 1).setUnlocalizedName("citrine_chestplate").setTextureName(Reference.MOD_ID + ":citrine_chestplate").setCreativeTab(LuvasMod.tabLUV);
		citrine_leggings = new Armor(citrineA, 2).setUnlocalizedName("citrine_leggings").setTextureName(Reference.MOD_ID + ":citrine_leggings").setCreativeTab(LuvasMod.tabLUV);
		citrine_boots = new Armor(citrineA, 3).setUnlocalizedName("citrine_boots").setTextureName(Reference.MOD_ID + ":citrine_boots").setCreativeTab(LuvasMod.tabLUV);
		citrine_sword = new Sword(citrineT).setUnlocalizedName("citrine_sword").setTextureName(Reference.MOD_ID + ":citrine_sword").setCreativeTab(LuvasMod.tabLUV);
		citrine_pickaxe = new Pickaxe(citrineT).setUnlocalizedName("citrine_pickaxe").setTextureName(Reference.MOD_ID + ":citrine_pickaxe").setCreativeTab(LuvasMod.tabLUV);
		citrine_axe = new Axe(citrineT).setUnlocalizedName("citrine_axe").setTextureName(Reference.MOD_ID + ":citrine_axe").setCreativeTab(LuvasMod.tabLUV);
		citrine_shovel = new Shovel(citrineT).setUnlocalizedName("citrine_shovel").setTextureName(Reference.MOD_ID + ":citrine_shovel").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(citrine_helmet, "citrine_helmet");
		GameRegistry.registerItem(citrine_chestplate, "citrine_chestplate");
		GameRegistry.registerItem(citrine_leggings, "citrine_leggings");
		GameRegistry.registerItem(citrine_boots, "citrine_boots");
		GameRegistry.registerItem(citrine_sword, "citrine_sword");
		GameRegistry.registerItem(citrine_pickaxe, "citrine_pickaxe");
		GameRegistry.registerItem(citrine_axe, "citrine_axe");
		GameRegistry.registerItem(citrine_shovel, "citrine_shovel");
		
		
		
		
		
		magma_bucket = new Item().setUnlocalizedName("magma_bucket").setTextureName(Reference.MOD_ID + ":magma_bucket").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(magma_bucket, "magma_bucket");
		magma_compressed = new Item().setUnlocalizedName("magma_compressed").setTextureName(Reference.MOD_ID + ":magma_compressed").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(magma_compressed, "magma_compressed");
		renforced_luvasite = new Item().setUnlocalizedName("renforced_luvasite").setTextureName(Reference.MOD_ID + ":renforced_luvasite").setCreativeTab(LuvasMod.tabLUV);
		GameRegistry.registerItem(renforced_luvasite, "renforced_luvasite");
			
		
			
		
			cherry = new ItemFood(10, false).setUnlocalizedName("cherry").setTextureName(Reference.MOD_ID + ":cherry").setCreativeTab(LuvasMod.tabLUV);
			GameRegistry.registerItem(cherry, "cherry");
		
			thaylium_sword = new Sword(thayliumT).setUnlocalizedName("thaylium_sword").setTextureName(Reference.MOD_ID + ":thaylium_sword").setCreativeTab(LuvasMod.tabLUV);
			thaylium_pickaxe = new Pickaxe(thayliumT).setUnlocalizedName("thaylium_pickaxe").setTextureName(Reference.MOD_ID + ":thaylium_pickaxe").setCreativeTab(LuvasMod.tabLUV);
			thaylium_axe = new Axe(thayliumT).setUnlocalizedName("thaylium_axe").setTextureName(Reference.MOD_ID + ":thaylium_axe").setCreativeTab(LuvasMod.tabLUV);
			thaylium_shovel = new Shovel(thayliumT).setUnlocalizedName("thaylium_shovel").setTextureName(Reference.MOD_ID + ":thaylium_shovel").setCreativeTab(LuvasMod.tabLUV);
			GameRegistry.registerItem(thaylium_sword, "thaylium_sword");
			GameRegistry.registerItem(thaylium_pickaxe, "thaylium_pickaxe");
			GameRegistry.registerItem(thaylium_axe, "thaylium_axe");
			GameRegistry.registerItem(thaylium_shovel, "thaylium_shovel");
			luvasite_sword = new Sword(luvasiteT).setUnlocalizedName("luvasite_sword").setTextureName(Reference.MOD_ID + ":luvasite_sword").setCreativeTab(LuvasMod.tabLUV);
			luvasite_pickaxe = new Pickaxe(luvasiteT).setUnlocalizedName("luvasite_pickaxe").setTextureName(Reference.MOD_ID + ":luvasite_pickaxe").setCreativeTab(LuvasMod.tabLUV);
			luvasite_axe = new Axe(luvasiteT).setUnlocalizedName("luvasite_axe").setTextureName(Reference.MOD_ID + ":luvasite_axe").setCreativeTab(LuvasMod.tabLUV);
			luvasite_shovel = new Shovel(luvasiteT).setUnlocalizedName("luvasite_shovel").setTextureName(Reference.MOD_ID + ":luvasite_shovel").setCreativeTab(LuvasMod.tabLUV);
			GameRegistry.registerItem(luvasite_sword, "luvasite_sword");
			GameRegistry.registerItem(luvasite_pickaxe, "luvasite_pickaxe");
			GameRegistry.registerItem(luvasite_axe, "luvasite_axe");
			GameRegistry.registerItem(luvasite_shovel, "luvasite_shovel");
			rubis_sword = new Sword(rubisT).setUnlocalizedName("rubis_sword").setTextureName(Reference.MOD_ID + ":rubis_sword").setCreativeTab(LuvasMod.tabLUV);
			rubis_pickaxe = new Pickaxe(rubisT).setUnlocalizedName("rubis_pickaxe").setTextureName(Reference.MOD_ID + ":rubis_pickaxe").setCreativeTab(LuvasMod.tabLUV);
			rubis_axe = new Axe(rubisT).setUnlocalizedName("rubis_axe").setTextureName(Reference.MOD_ID + ":rubis_axe").setCreativeTab(LuvasMod.tabLUV);
			rubis_shovel = new Shovel(rubisT).setUnlocalizedName("rubis_shovel").setTextureName(Reference.MOD_ID + ":rubis_shovel").setCreativeTab(LuvasMod.tabLUV);
			GameRegistry.registerItem(rubis_sword, "rubis_sword");
			GameRegistry.registerItem(rubis_pickaxe, "rubis_pickaxe");
			GameRegistry.registerItem(rubis_axe, "rubis_axe");
			GameRegistry.registerItem(rubis_shovel, "rubis_shovel");
			saphir_sword = new Sword(saphirT).setUnlocalizedName("saphir_sword").setTextureName(Reference.MOD_ID + ":saphir_sword").setCreativeTab(LuvasMod.tabLUV);
			saphir_pickaxe = new Pickaxe(saphirT).setUnlocalizedName("saphir_pickaxe").setTextureName(Reference.MOD_ID + ":saphir_pickaxe").setCreativeTab(LuvasMod.tabLUV);
			saphir_axe = new Axe(saphirT).setUnlocalizedName("saphir_axe").setTextureName(Reference.MOD_ID + ":saphir_axe").setCreativeTab(LuvasMod.tabLUV);
			saphir_shovel = new Shovel(saphirT).setUnlocalizedName("saphir_shovel").setTextureName(Reference.MOD_ID + ":saphir_shovel").setCreativeTab(LuvasMod.tabLUV);
			GameRegistry.registerItem(saphir_sword, "saphir_sword");
			GameRegistry.registerItem(saphir_pickaxe, "saphir_pickaxe");
			GameRegistry.registerItem(saphir_axe, "saphir_axe");
			GameRegistry.registerItem(saphir_shovel, "saphir_shovel");
			obsidian_sword = new Sword(obsidianT).setUnlocalizedName("obsidian_sword").setTextureName(Reference.MOD_ID + ":obsidian_sword").setCreativeTab(LuvasMod.tabLUV);
			obsidian_axe = new Pickaxe(obsidianT).setUnlocalizedName("obsidian_axe").setTextureName(Reference.MOD_ID + ":obsidian_axe").setCreativeTab(LuvasMod.tabLUV);
			obsidian_pickaxe = new Axe(obsidianT).setUnlocalizedName("obsidian_pickaxe").setTextureName(Reference.MOD_ID + ":obsidian_pickaxe").setCreativeTab(LuvasMod.tabLUV);
			obsidian_shovel = new Shovel(obsidianT).setUnlocalizedName("obsidian_shovel").setTextureName(Reference.MOD_ID + ":obsidian_shovel").setCreativeTab(LuvasMod.tabLUV);
			GameRegistry.registerItem(obsidian_sword, "obsidian_sword");
			GameRegistry.registerItem(obsidian_axe, "obsidian_axe");
			GameRegistry.registerItem(obsidian_pickaxe, "obsidian_pickaxe");
			GameRegistry.registerItem(obsidian_shovel, "obsidian_shovel");
			
			thaylium_helmet = new Armor(thayliumA, 0).setUnlocalizedName("thaylium_helmet").setTextureName(Reference.MOD_ID + ":thaylium_helmet").setCreativeTab(LuvasMod.tabLUV);
			thaylium_chestplate = new Armor(thayliumA, 1).setUnlocalizedName("thaylium_chestplate").setTextureName(Reference.MOD_ID + ":thaylium_chestplate").setCreativeTab(LuvasMod.tabLUV);
			thaylium_leggings = new Armor(thayliumA, 2).setUnlocalizedName("thaylium_leggings").setTextureName(Reference.MOD_ID + ":thaylium_leggings").setCreativeTab(LuvasMod.tabLUV);
			thaylium_boots = new Armor(thayliumA, 3).setUnlocalizedName("thaylium_boots").setTextureName(Reference.MOD_ID + ":thaylium_boots").setCreativeTab(LuvasMod.tabLUV);
			GameRegistry.registerItem(thaylium_helmet, "thaylium_helmet");
			GameRegistry.registerItem(thaylium_chestplate, "thaylium_chestplate");
			GameRegistry.registerItem(thaylium_leggings, "thaylium_leggings");
			GameRegistry.registerItem(thaylium_boots, "thaylium_boots");
			luvasite_helmet = new Armor(luvasiteA, 0).setUnlocalizedName("luvasite_helmet").setTextureName(Reference.MOD_ID + ":luvasite_helmet").setCreativeTab(LuvasMod.tabLUV);
			luvasite_chestplate = new Armor(luvasiteA, 1).setUnlocalizedName("luvasite_chestplate").setTextureName(Reference.MOD_ID + ":luvasite_chestplate").setCreativeTab(LuvasMod.tabLUV);
			luvasite_leggings = new Armor(luvasiteA, 2).setUnlocalizedName("luvasite_leggings").setTextureName(Reference.MOD_ID + ":luvasite_leggings").setCreativeTab(LuvasMod.tabLUV);
			luvasite_boots = new Armor(luvasiteA, 3).setUnlocalizedName("luvasite_boots").setTextureName(Reference.MOD_ID + ":luvasite_boots").setCreativeTab(LuvasMod.tabLUV);
			GameRegistry.registerItem(luvasite_helmet, "luvasite_helmet");
			GameRegistry.registerItem(luvasite_chestplate, "luvasite_chestplate");
			GameRegistry.registerItem(luvasite_leggings, "luvasite_leggings");
			GameRegistry.registerItem(luvasite_boots, "luvasite_boots");
			rubis_helmet = new Armor(rubisA, 0).setUnlocalizedName("rubis_helmet").setTextureName(Reference.MOD_ID + ":rubis_helmet").setCreativeTab(LuvasMod.tabLUV);
			rubis_chestplate = new Armor(rubisA, 1).setUnlocalizedName("rubis_chestplate").setTextureName(Reference.MOD_ID + ":rubis_chestplate").setCreativeTab(LuvasMod.tabLUV);
			rubis_leggings = new Armor(rubisA, 2).setUnlocalizedName("rubis_leggings").setTextureName(Reference.MOD_ID + ":rubis_leggings").setCreativeTab(LuvasMod.tabLUV);
			rubis_boots = new Armor(rubisA, 3).setUnlocalizedName("rubis_boots").setTextureName(Reference.MOD_ID + ":rubis_boots").setCreativeTab(LuvasMod.tabLUV);
			GameRegistry.registerItem(rubis_helmet, "rubis_helmet");
			GameRegistry.registerItem(rubis_chestplate, "rubis_chestplate");
			GameRegistry.registerItem(rubis_leggings, "rubis_leggings");
			GameRegistry.registerItem(rubis_boots, "rubis_boots");
			saphir_helmet = new Armor(saphirA, 0).setUnlocalizedName("saphir_helmet").setTextureName(Reference.MOD_ID + ":saphir_helmet").setCreativeTab(LuvasMod.tabLUV);
			saphir_chestplate = new Armor(saphirA, 1).setUnlocalizedName("saphir_chestplate").setTextureName(Reference.MOD_ID + ":saphir_chestplate").setCreativeTab(LuvasMod.tabLUV);
			saphir_leggings = new Armor(saphirA, 2).setUnlocalizedName("saphir_leggings").setTextureName(Reference.MOD_ID + ":saphir_leggings").setCreativeTab(LuvasMod.tabLUV);
			saphir_boots = new Armor(saphirA, 3).setUnlocalizedName("saphir_boots").setTextureName(Reference.MOD_ID + ":saphir_boots").setCreativeTab(LuvasMod.tabLUV);
			GameRegistry.registerItem(saphir_helmet, "saphir_helmet");
			GameRegistry.registerItem(saphir_chestplate, "saphir_chestplate");
			GameRegistry.registerItem(saphir_leggings, "saphir_leggings");
			GameRegistry.registerItem(saphir_boots, "saphir_boots");
			obsidian_helmet = new Armor(obsidianA, 0).setUnlocalizedName("obsidian_helmet").setTextureName(Reference.MOD_ID + ":obsidian_helmet").setCreativeTab(LuvasMod.tabLUV);
			obsidian_chestplate = new Armor(obsidianA, 1).setUnlocalizedName("obsidian_chestplate").setTextureName(Reference.MOD_ID + ":obsidian_chestplate").setCreativeTab(LuvasMod.tabLUV);
			obsidian_leggings = new Armor(obsidianA, 2).setUnlocalizedName("obsidian_leggings").setTextureName(Reference.MOD_ID + ":obsidian_leggings").setCreativeTab(LuvasMod.tabLUV);
			obsidian_boots = new Armor(obsidianA, 3).setUnlocalizedName("obsidian_boots").setTextureName(Reference.MOD_ID + ":obsidian_boots").setCreativeTab(LuvasMod.tabLUV);
			GameRegistry.registerItem(obsidian_helmet, "obsidian_helmet");
			GameRegistry.registerItem(obsidian_chestplate, "obsidian_chestplate");
			GameRegistry.registerItem(obsidian_leggings, "obsidian_leggings");
			GameRegistry.registerItem(obsidian_boots, "obsidian_boots");
			
			
			

			GameRegistry.addShapelessRecipe(new ItemStack(BlockMod.dark_oak_fence, 1), new Object[] { Blocks.fence});
			GameRegistry.addShapelessRecipe(new ItemStack(BlockMod.birch_fence, 1), new Object[] { BlockMod.dark_oak_fence});
			GameRegistry.addShapelessRecipe(new ItemStack(BlockMod.jungle_fence, 1), new Object[] { BlockMod.birch_fence});
			GameRegistry.addShapelessRecipe(new ItemStack(BlockMod.spruce_fence, 1), new Object[] { BlockMod.jungle_fence});
			GameRegistry.addShapelessRecipe(new ItemStack(BlockMod.acacia_fence, 1), new Object[] { BlockMod.spruce_fence});
			GameRegistry.addShapelessRecipe(new ItemStack(Blocks.fence, 1), new Object[] { BlockMod.acacia_fence});
			
			
			GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.cherryseed, 4), new Object[] { ItemMod.cherry });
			GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.strawberry_seed, 4), new Object[] { ItemMod.fraise });
			GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.blueberry_seed, 4), new Object[] { ItemMod.blueberry });
			GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.strawberry_seed, 1), new Object[] { ItemMod.fraise, Items.wheat_seeds });
			GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.blueberry_seed, 1), new Object[] { ItemMod.blueberry, Items.wheat_seeds });
			
			
			
		    GameRegistry.addRecipe(new ItemStack(ItemMod.luvasite, 1), new Object[] { "## ", "## ", "   ", Character.valueOf('#'), ItemMod.luvasite_fragment});
		    GameRegistry.addRecipe(new ItemStack(ItemMod.luvasite, 1), new Object[] { " ##", " ##", "   ", Character.valueOf('#'), ItemMod.luvasite_fragment});
		    GameRegistry.addRecipe(new ItemStack(ItemMod.luvasite, 1), new Object[] { "   ", " ##", " ##", Character.valueOf('#'), ItemMod.luvasite_fragment});
		    GameRegistry.addRecipe(new ItemStack(ItemMod.luvasite, 1), new Object[] { "   ", "## ", "## ", Character.valueOf('#'), ItemMod.luvasite_fragment});
			
			GameRegistry.addShapelessRecipe(new ItemStack(BlockMod.lightblock, 1), new Object[] { Blocks.glowstone});
			GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.amethyst, 9), new Object[] { BlockMod.amethyst_block });
			GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.topaze, 9), new Object[] { BlockMod.topaze_block });
			GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.citrine_pure, 9), new Object[] { BlockMod.citrine_block });
			GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.adamantium, 9), new Object[] { BlockMod.adamantium_block });
			GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.luvasite, 9), new Object[] { BlockMod.luvasite_block });
			GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.rubis, 9), new Object[] { BlockMod.rubis_block });
			GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.saphir, 9), new Object[] { BlockMod.saphir_block });
			GameRegistry.addShapelessRecipe(new ItemStack(ItemMod.obsidian_ingot, 9), new Object[] { BlockMod.renforced_obsidian });
			
			GameRegistry.addRecipe(new ItemStack(ItemMod.god_staff, 4), new Object[] { "RAS", "L#L", "CGT", Character.valueOf('#'), ItemMod.god_staff_empty, Character.valueOf('G'), BlockMod.adamantium_block, Character.valueOf('A'), BlockMod.amethyst_block, Character.valueOf('R'), BlockMod.rubis_block, Character.valueOf('S'), BlockMod.saphir_block, Character.valueOf('L'), BlockMod.luvasite_block, Character.valueOf('C'), BlockMod.citrine_block, Character.valueOf('T'), BlockMod.topaze_block});
			GameRegistry.addRecipe(new ItemStack(ItemMod.god_staff_empty, 1), new Object[] { "  #", " # ", "#  ", Character.valueOf('#'), ItemMod.thaylium});
			GameRegistry.addRecipe(new ItemStack(ItemMod.god_staff_empty, 1), new Object[] { "#  ", " # ", "  #", Character.valueOf('#'), ItemMod.thaylium});

			
			GameRegistry.addRecipe(new ItemStack(BlockMod.glowstone_fence, 3), new Object[] { "###", "###", "   ", Character.valueOf('#'), Blocks.glowstone});
			
			 GameRegistry.addRecipe(new ItemStack(BlockMod.quartz_fence, 3), new Object[] { "###", "###", "   ", Character.valueOf('#'), Blocks.quartz_block});
			GameRegistry.addRecipe(new ItemStack(BlockMod.glowstone_fence, 3), new Object[] { "   ", "###", "###", Character.valueOf('#'), Blocks.glowstone});
			 GameRegistry.addRecipe(new ItemStack(BlockMod.quartz_fence, 3), new Object[] { "   ", "###", "###", Character.valueOf('#'), Blocks.quartz_block});
			 GameRegistry.addRecipe(new ItemStack(BlockMod.topaze_block, 1), new Object[] { "###", "###", "###", Character.valueOf('#'), ItemMod.topaze });
			 GameRegistry.addRecipe(new ItemStack(BlockMod.adamantium_block, 1), new Object[] { "###", "###", "###", Character.valueOf('#'), ItemMod.adamantium });
			 GameRegistry.addRecipe(new ItemStack(BlockMod.citrine_block, 1), new Object[] { "###", "###", "###", Character.valueOf('#'), ItemMod.citrine_pure });
			 GameRegistry.addRecipe(new ItemStack(BlockMod.amethyst_block, 1), new Object[] { "###", "###", "###", Character.valueOf('#'), ItemMod.amethyst });
		    GameRegistry.addRecipe(new ItemStack(BlockMod.luvasite_block, 1), new Object[] { "###", "###", "###", Character.valueOf('#'), ItemMod.luvasite });
		    GameRegistry.addRecipe(new ItemStack(BlockMod.rubis_block, 1), new Object[] { "###", "###", "###", Character.valueOf('#'), ItemMod.rubis });
		    GameRegistry.addRecipe(new ItemStack(BlockMod.saphir_block, 1), new Object[] { "###", "###", "###", Character.valueOf('#'), ItemMod.saphir });
		    GameRegistry.addRecipe(new ItemStack(BlockMod.renforced_obsidian, 1), new Object[] { "###", "###", "###", Character.valueOf('#'), ItemMod.obsidian_ingot });
	
		    GameRegistry.addRecipe(new ItemStack(ItemMod.renforced_luvasite, 1), new Object[] { "###", "###", "###", Character.valueOf('#'), BlockMod.luvasite_block});
		   
		    GameRegistry.addRecipe(new ItemStack(ItemMod.magma_bucket, 1), new Object[] { "###", "#L#", "###", Character.valueOf('#'), BlockMod.renforced_obsidian, Character.valueOf('L'), Items.lava_bucket });	    
		    GameRegistry.addSmelting(ItemMod.magma_bucket, new ItemStack(ItemMod.magma_compressed, 1), 5.0F);
		    
		    GameRegistry.addRecipe(new ItemStack(ItemMod.thaylium, 4), new Object[] { "###", "OLO", "###", Character.valueOf('#'), ItemMod.luvasite, Character.valueOf('O'), ItemMod.renforced_luvasite, Character.valueOf('L'), ItemMod.magma_compressed });
			
		    GameRegistry.addRecipe(new ItemStack(ItemMod.adamantium_sword, 1), new Object[] { " # ", " # ", " B ", Character.valueOf('#'), ItemMod.adamantium , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.citrine_sword, 1), new Object[] { " # ", " # ", " B ", Character.valueOf('#'), ItemMod.citrine_pure , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.amethyst_sword, 1), new Object[] { " # ", " # ", " B ", Character.valueOf('#'), ItemMod.amethyst , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.topaze_sword, 1), new Object[] { " # ", " # ", " B ", Character.valueOf('#'), ItemMod.topaze , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.thaylium_sword, 1), new Object[] { " # ", " # ", " B ", Character.valueOf('#'), ItemMod.thaylium , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.luvasite_sword, 1), new Object[] { " # ", " # ", " B ", Character.valueOf('#'), ItemMod.luvasite , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.rubis_sword, 1), new Object[] { " # ", " # ", " B ", Character.valueOf('#'), ItemMod.rubis , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.saphir_sword, 1), new Object[] { " # ", " # ", " B ", Character.valueOf('#'), ItemMod.saphir , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.obsidian_sword, 1), new Object[] { " # ", " # ", " B ", Character.valueOf('#'), BlockMod.renforced_obsidian , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.topaze_sword, 1), new Object[] { " # ", " # ", " B ", Character.valueOf('#'), ItemMod.topaze , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.emerald_sword, 1), new Object[] { " # ", " # ", " B ", Character.valueOf('#'), Items.emerald , Character.valueOf('B'), Items.stick });

		    
		    GameRegistry.addRecipe(new ItemStack(ItemMod.adamantium_shovel, 1), new Object[] { " # ", " B ", " B ", Character.valueOf('#'), ItemMod.adamantium , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.citrine_shovel, 1), new Object[] { " # ", " B ", " B ", Character.valueOf('#'), ItemMod.citrine_pure , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.amethyst_shovel, 1), new Object[] { " # ", " B ", " B ", Character.valueOf('#'), ItemMod.amethyst , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.topaze_shovel, 1), new Object[] { " # ", " B ", " B ", Character.valueOf('#'), ItemMod.topaze , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.thaylium_shovel, 1), new Object[] { " # ", " B ", " B ", Character.valueOf('#'), ItemMod.thaylium , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.luvasite_shovel, 1), new Object[] { " # ", " B ", " B ", Character.valueOf('#'), ItemMod.luvasite , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.rubis_shovel, 1), new Object[] { " # ", " B ", " B ", Character.valueOf('#'), ItemMod.rubis , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.saphir_shovel, 1), new Object[] { " # ", " B ", " B ", Character.valueOf('#'), ItemMod.saphir , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.obsidian_shovel, 1), new Object[] { " # ", " B ", " B ", Character.valueOf('#'), BlockMod.renforced_obsidian , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.topaze_shovel, 1), new Object[] { " # ", " B ", " B ", Character.valueOf('#'), ItemMod.topaze , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.emerald_shovel, 1), new Object[] { " # ", " B ", " B ", Character.valueOf('#'), Items.emerald , Character.valueOf('B'), Items.stick });

		    GameRegistry.addRecipe(new ItemStack(ItemMod.thaylium_hammer, 1), new Object[] { "###", "#B#", " B ", Character.valueOf('#'), ItemMod.thaylium , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.luvasite_multitool, 1), new Object[] { "###", "#B#", " B ", Character.valueOf('#'), ItemMod.luvasite , Character.valueOf('B'), Items.stick });

		    
		    GameRegistry.addRecipe(new ItemStack(ItemMod.adamantium_pickaxe, 1), new Object[] { "###", " B ", " B ", Character.valueOf('#'), ItemMod.adamantium , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.citrine_pickaxe, 1), new Object[] { "###", " B ", " B ", Character.valueOf('#'), ItemMod.citrine_pure , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.amethyst_pickaxe, 1), new Object[] { "###", " B ", " B ", Character.valueOf('#'), ItemMod.amethyst , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.topaze_pickaxe, 1), new Object[] { "###", " B ", " B ", Character.valueOf('#'), ItemMod.topaze , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.thaylium_pickaxe, 1), new Object[] { "###", " B ", " B ", Character.valueOf('#'), ItemMod.thaylium , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.luvasite_pickaxe, 1), new Object[] { "###", " B ", " B ", Character.valueOf('#'), ItemMod.luvasite , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.rubis_pickaxe, 1), new Object[] { "###", " B ", " B ", Character.valueOf('#'), ItemMod.rubis , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.saphir_pickaxe, 1), new Object[] { "###", " B ", " B ", Character.valueOf('#'), ItemMod.saphir , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.obsidian_pickaxe, 1), new Object[] { "###", " B ", " B ", Character.valueOf('#'), BlockMod.renforced_obsidian , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.topaze_pickaxe, 1), new Object[] { "###", " B ", " B ", Character.valueOf('#'), ItemMod.topaze , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.emerald_pickaxe, 1), new Object[] { "###", " B ", " B ", Character.valueOf('#'), Items.emerald, Character.valueOf('B'), Items.stick });

		    
		    GameRegistry.addRecipe(new ItemStack(ItemMod.adamantium_axe, 1), new Object[] { "## ", "#B ", " B ", Character.valueOf('#'), ItemMod.adamantium , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.citrine_axe, 1), new Object[] { "## ", "#B ", " B ", Character.valueOf('#'), ItemMod.citrine_pure , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.amethyst_axe, 1), new Object[] { "## ", "#B ", " B ", Character.valueOf('#'), ItemMod.amethyst , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.topaze_axe, 1), new Object[] { "## ", "#B ", " B ", Character.valueOf('#'), ItemMod.topaze , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.thaylium_axe, 1), new Object[] { "## ", "#B ", " B ", Character.valueOf('#'), ItemMod.thaylium , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.luvasite_axe, 1), new Object[] { "## ", "#B ", " B ", Character.valueOf('#'), ItemMod.luvasite , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.rubis_axe, 1), new Object[] { "## ", "#B ", " B ", Character.valueOf('#'), ItemMod.rubis , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.saphir_axe, 1), new Object[] { "## ", "#B ", " B ", Character.valueOf('#'), ItemMod.saphir , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.obsidian_axe, 1), new Object[] { "## ", "#B ", " B ", Character.valueOf('#'), BlockMod.renforced_obsidian , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.topaze_axe, 1), new Object[] { "## ", "#B ", " B ", Character.valueOf('#'), ItemMod.topaze , Character.valueOf('B'), Items.stick });

		    GameRegistry.addRecipe(new ItemStack(ItemMod.emerald_axe, 1), new Object[] { "## ", "#B ", " B ", Character.valueOf('#'), Items.emerald , Character.valueOf('B'), Items.stick });

		    GameRegistry.addRecipe(new ItemStack(ItemMod.emerald_axe, 1), new Object[] { " ##", " B#", " B ", Character.valueOf('#'), Items.emerald , Character.valueOf('B'), Items.stick });
		    
		    GameRegistry.addRecipe(new ItemStack(ItemMod.adamantium_axe, 1), new Object[] { " ##", " B#", " B ", Character.valueOf('#'), ItemMod.adamantium , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.citrine_axe, 1), new Object[] { " ##", " B#", " B ", Character.valueOf('#'), ItemMod.citrine_pure , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.amethyst_axe, 1), new Object[] { " ##", " B#", " B ", Character.valueOf('#'), ItemMod.amethyst , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.topaze_axe, 1), new Object[] { " ##", " B#", " B ", Character.valueOf('#'), ItemMod.topaze , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.thaylium_axe, 1), new Object[] { " ##", " B#", " B ", Character.valueOf('#'), ItemMod.thaylium , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.luvasite_axe, 1), new Object[] { " ##", " B#", " B ", Character.valueOf('#'), ItemMod.luvasite , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.rubis_axe, 1), new Object[] { " ##", " B#", " B ", Character.valueOf('#'), ItemMod.rubis , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.saphir_axe, 1), new Object[] { " ##", " B#", " B ", Character.valueOf('#'), ItemMod.saphir , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.obsidian_axe, 1), new Object[] { " ##", " B#", " B ", Character.valueOf('#'), BlockMod.renforced_obsidian , Character.valueOf('B'), Items.stick });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.topaze_axe, 1), new Object[] { " ##", " B#", " B ", Character.valueOf('#'), ItemMod.topaze , Character.valueOf('B'), Items.stick });

		    GameRegistry.addRecipe(new ItemStack(ItemMod.emerald_helmet, 1), new Object[] { "###", "# #", "   ", Character.valueOf('#'), Items.emerald });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.emerald_chestplate, 1), new Object[] { "# #", "###", "###", Character.valueOf('#'), Items.emerald });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.emerald_leggings, 1), new Object[] { "###", "# #", "# #", Character.valueOf('#'), Items.emerald });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.emerald_boots, 1), new Object[] { "   ", "# #", "# #", Character.valueOf('#'), Items.emerald });
		    

		    GameRegistry.addRecipe(new ItemStack(ItemMod.topaze_helmet, 1), new Object[] { "###", "# #", "   ", Character.valueOf('#'), ItemMod.topaze });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.topaze_chestplate, 1), new Object[] { "# #", "###", "###", Character.valueOf('#'), ItemMod.topaze });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.topaze_leggings, 1), new Object[] { "###", "# #", "# #", Character.valueOf('#'), ItemMod.topaze });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.topaze_boots, 1), new Object[] { "   ", "# #", "# #", Character.valueOf('#'), ItemMod.topaze });
		    
		    GameRegistry.addRecipe(new ItemStack(ItemMod.adamantium_helmet, 1), new Object[] { "###", "# #", "   ", Character.valueOf('#'), ItemMod.adamantium });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.adamantium_chestplate, 1), new Object[] { "# #", "###", "###", Character.valueOf('#'), ItemMod.adamantium });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.adamantium_leggings, 1), new Object[] { "###", "# #", "# #", Character.valueOf('#'), ItemMod.adamantium });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.adamantium_boots, 1), new Object[] { "   ", "# #", "# #", Character.valueOf('#'), ItemMod.adamantium });
		    
		    GameRegistry.addRecipe(new ItemStack(ItemMod.citrine_helmet, 1), new Object[] { "###", "# #", "   ", Character.valueOf('#'), ItemMod.citrine_pure });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.citrine_chestplate, 1), new Object[] { "# #", "###", "###", Character.valueOf('#'), ItemMod.citrine_pure });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.citrine_leggings, 1), new Object[] { "###", "# #", "# #", Character.valueOf('#'), ItemMod.citrine_pure });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.citrine_boots, 1), new Object[] { "   ", "# #", "# #", Character.valueOf('#'), ItemMod.citrine_pure });
		    
		    GameRegistry.addRecipe(new ItemStack(ItemMod.amethyst_helmet, 1), new Object[] { "###", "# #", "   ", Character.valueOf('#'), ItemMod.amethyst });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.amethyst_chestplate, 1), new Object[] { "# #", "###", "###", Character.valueOf('#'), ItemMod.amethyst });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.amethyst_leggings, 1), new Object[] { "###", "# #", "# #", Character.valueOf('#'), ItemMod.amethyst });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.amethyst_boots, 1), new Object[] { "   ", "# #", "# #", Character.valueOf('#'), ItemMod.amethyst });
		    
		    GameRegistry.addRecipe(new ItemStack(ItemMod.topaze_helmet, 1), new Object[] { "###", "# #", "   ", Character.valueOf('#'), ItemMod.topaze });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.topaze_chestplate, 1), new Object[] { "# #", "###", "###", Character.valueOf('#'), ItemMod.topaze });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.topaze_leggings, 1), new Object[] { "###", "# #", "# #", Character.valueOf('#'), ItemMod.topaze });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.topaze_boots, 1), new Object[] { "   ", "# #", "# #", Character.valueOf('#'), ItemMod.topaze });
		    
		    GameRegistry.addRecipe(new ItemStack(ItemMod.wings, 1), new Object[] { "W W", "#B#", "###", Character.valueOf('#'), ItemMod.luvasite, Character.valueOf('B'), BlockMod.luvasite_block, Character.valueOf('W'), Items.feather });

		    
		    GameRegistry.addRecipe(new ItemStack(ItemMod.thaylium_helmet, 1), new Object[] { "###", "# #", "   ", Character.valueOf('#'), ItemMod.thaylium });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.thaylium_chestplate, 1), new Object[] { "# #", "###", "###", Character.valueOf('#'), ItemMod.thaylium });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.thaylium_leggings, 1), new Object[] { "###", "# #", "# #", Character.valueOf('#'), ItemMod.thaylium });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.thaylium_boots, 1), new Object[] { "   ", "# #", "# #", Character.valueOf('#'), ItemMod.thaylium });
		    
		    GameRegistry.addRecipe(new ItemStack(ItemMod.luvasite_helmet, 1), new Object[] { "###", "# #", "   ", Character.valueOf('#'), ItemMod.luvasite });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.luvasite_chestplate, 1), new Object[] { "# #", "###", "###", Character.valueOf('#'), ItemMod.luvasite });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.luvasite_leggings, 1), new Object[] { "###", "# #", "# #", Character.valueOf('#'), ItemMod.luvasite });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.luvasite_boots, 1), new Object[] { "   ", "# #", "# #", Character.valueOf('#'), ItemMod.luvasite });
		    
		    GameRegistry.addRecipe(new ItemStack(ItemMod.rubis_helmet, 1), new Object[] { "###", "# #", "   ", Character.valueOf('#'), ItemMod.rubis });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.rubis_chestplate, 1), new Object[] { "# #", "###", "###", Character.valueOf('#'), ItemMod.rubis });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.rubis_leggings, 1), new Object[] { "###", "# #", "# #", Character.valueOf('#'), ItemMod.rubis });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.rubis_boots, 1), new Object[] { "   ", "# #", "# #", Character.valueOf('#'), ItemMod.rubis });
		    
		    GameRegistry.addRecipe(new ItemStack(ItemMod.saphir_helmet, 1), new Object[] { "###", "# #", "   ", Character.valueOf('#'), ItemMod.saphir });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.saphir_chestplate, 1), new Object[] { "# #", "###", "###", Character.valueOf('#'), ItemMod.saphir });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.saphir_leggings, 1), new Object[] { "###", "# #", "# #", Character.valueOf('#'), ItemMod.saphir });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.saphir_boots, 1), new Object[] { "   ", "# #", "# #", Character.valueOf('#'), ItemMod.saphir });
		    
		    GameRegistry.addRecipe(new ItemStack(ItemMod.obsidian_helmet, 1), new Object[] { "###", "# #", "   ", Character.valueOf('#'), BlockMod.renforced_obsidian });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.obsidian_chestplate, 1), new Object[] { "# #", "###", "###", Character.valueOf('#'), BlockMod.renforced_obsidian });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.obsidian_leggings, 1), new Object[] { "###", "# #", "# #", Character.valueOf('#'), BlockMod.renforced_obsidian });
		    GameRegistry.addRecipe(new ItemStack(ItemMod.obsidian_boots, 1), new Object[] { "   ", "# #", "# #", Character.valueOf('#'), BlockMod.renforced_obsidian });
		    
			
			
			
		}


	public static void items() {
		// TODO Auto-generated method stub
		
	}
	
		
		
	}*/

