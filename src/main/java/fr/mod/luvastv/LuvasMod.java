package fr.mod.luvastv;


import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.Mod.Instance;
import cpw.mods.fml.common.ObfuscationReflectionHelper;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cpw.mods.fml.common.registry.EntityRegistry;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.relauncher.ReflectionHelper;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
//import fr.mod.luvastv.gui.GuiCustomMainMenu;
//import fr.mod.luvastv.gui.GuiInGame;
import fr.mod.luvastv.init.BlockMod;
import fr.mod.luvastv.init.CraftMod;
import fr.mod.luvastv.init.ItemMod;
//import fr.mod.luvastv.potion.FlyingPotion;
import fr.mod.luvastv.proxy.CommonProxy;
import fr.mod.luvastv.world.WorldRegister;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiIngameMenu;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemTool;
import net.minecraftforge.common.MinecraftForge;

@Mod(modid = Reference.MOD_ID, name = Reference.MOD_NAME, version = Reference.VERSION)

public class LuvasMod
{
    @Instance(Reference.MOD_ID)
    public static LuvasMod instance;
    
    @SidedProxy(clientSide = Reference.CLIENT_PROXY, serverSide = Reference.SERVER_PROXY)
    public static CommonProxy proxy;
    
	public static CreativeTabs tabLUV = new CreativeTabs("tabLUV")
	{



@SideOnly(Side.CLIENT)
public Item getTabIconItem()
{
	return ItemMod.luvasite;
}

	};
    @EventHandler
    public void preInit(FMLPreInitializationEvent event)
    {

    	BlockMod.blocks();
    	ItemMod.items();
    	WorldRegister.mainRegsitry();
    
    }
    
    @EventHandler
    public void init(FMLInitializationEvent event)
    {
    	//FlyingPotion.flyingEffectID = 30;
    	
      /*  if(event.getSide().isClient())
        {
            FMLCommonHandler.instance().bus().register(this);
        }	
        
        MinecraftForge.EVENT_BUS.register(this);*/
        //MinecraftForge.EVENT_BUS.register(new OverlayRadar());
        
	
		proxy.registerRenders();
        
		
    }
    
    @EventHandler
    public void postInit(FMLPostInitializationEvent event)
    {
    	CraftMod.craft();
		/*FlyingPotion.loadEffects();
		FlyingPotion.Register();*/
    	
    	
    	
    }
    
 /*   @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void onTick(TickEvent.ClientTickEvent event)
    {
        Minecraft mc = FMLClientHandler.instance().getClient();
        GuiScreen currentScreen = mc.currentScreen;
        GuiScreen customMenu = new GuiInGame();

        if (currentScreen instanceof GuiIngameMenu && !currentScreen.equals(customMenu)) {
        mc.displayGuiScreen(customMenu);
        }
        
        if(mc.currentScreen != null && mc.currentScreen.getClass().equals(GuiMainMenu.class))
        {
            mc.displayGuiScreen(new GuiCustomMainMenu());
            
            
        }
    }*/
}