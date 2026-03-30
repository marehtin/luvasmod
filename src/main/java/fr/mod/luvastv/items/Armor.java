package fr.mod.luvastv.items;


import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent.PlayerTickEvent;
import fr.mod.luvastv.Reference;
import fr.mod.luvastv.init.ItemMod;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.living.LivingEvent.LivingUpdateEvent;

public class Armor extends ItemArmor
{

    public Armor(ArmorMaterial material, int metaData)
    {
        super(material, 0, metaData);
    }
    
    public String getArmorTexture(ItemStack stack, Entity entity, int slot, String type)
    {
        if(stack.getItem() == ItemMod.obsidian_leggings)
        {
            return Reference.MOD_ID + ":textures/models/armor/obsidian_layer_2.png";
        }
       
        else if(stack.getItem() == ItemMod.obsidian_helmet || stack.getItem() == ItemMod.obsidian_chestplate || stack.getItem() == ItemMod.obsidian_boots)
        {
            return Reference.MOD_ID + ":textures/models/armor/obsidian_layer_1.png";
        }
        
        
        
        if(stack.getItem() == ItemMod.rubis_leggings)
        {
            return Reference.MOD_ID + ":textures/models/armor/rubis_layer_2.png";
        }
       
        else if(stack.getItem() == ItemMod.rubis_helmet || stack.getItem() == ItemMod.rubis_chestplate || stack.getItem() == ItemMod.rubis_boots)
        {
            return Reference.MOD_ID + ":textures/models/armor/rubis_layer_1.png";
        }
        
        
        
        
        if(stack.getItem() == ItemMod.saphir_leggings)
        {
            return Reference.MOD_ID + ":textures/models/armor/saphir_layer_2.png";
        }
       
        else if(stack.getItem() == ItemMod.saphir_helmet || stack.getItem() == ItemMod.saphir_chestplate || stack.getItem() == ItemMod.saphir_boots)
        {
            return Reference.MOD_ID + ":textures/models/armor/saphir_layer_1.png";
        }
        
        
        
        
        if(stack.getItem() == ItemMod.luvasite_leggings)
        {
            return Reference.MOD_ID + ":textures/models/armor/luvasite_layer_2.png";
        }
       
        else if(stack.getItem() == ItemMod.luvasite_helmet || stack.getItem() == ItemMod.luvasite_chestplate || stack.getItem() == ItemMod.luvasite_boots)
        {
            return Reference.MOD_ID + ":textures/models/armor/luvasite_layer_1.png";
        }
        
        
        
        
        if(stack.getItem() == ItemMod.thaylium_leggings)
        {
            return Reference.MOD_ID + ":textures/models/armor/thaylium_layer_2.png";
        }
       
        else if(stack.getItem() == ItemMod.thaylium_helmet || stack.getItem() == ItemMod.thaylium_chestplate || stack.getItem() == ItemMod.thaylium_boots)
        {
            return Reference.MOD_ID + ":textures/models/armor/thaylium_layer_1.png";
        
        
        }
        
        if(stack.getItem() == ItemMod.citrine_leggings)
        {
            return Reference.MOD_ID + ":textures/models/armor/citrine_layer_2.png";
        }
       
        else if(stack.getItem() == ItemMod.citrine_helmet || stack.getItem() == ItemMod.citrine_chestplate || stack.getItem() == ItemMod.citrine_boots)
        {
            return Reference.MOD_ID + ":textures/models/armor/citrine_layer_1.png";
        
        }
        
        if(stack.getItem() == ItemMod.amethyst_leggings)
        {
            return Reference.MOD_ID + ":textures/models/armor/amethyst_layer_2.png";
        }
       
        else if(stack.getItem() == ItemMod.amethyst_helmet || stack.getItem() == ItemMod.amethyst_chestplate || stack.getItem() == ItemMod.amethyst_boots)
        {
            return Reference.MOD_ID + ":textures/models/armor/amethyst_layer_1.png";
        
        }
        
        if(stack.getItem() == ItemMod.adamantium_leggings)
        {
            return Reference.MOD_ID + ":textures/models/armor/adamantium_layer_2.png";
        }
       
        else if(stack.getItem() == ItemMod.adamantium_helmet || stack.getItem() == ItemMod.adamantium_chestplate || stack.getItem() == ItemMod.adamantium_boots)
        {
            return Reference.MOD_ID + ":textures/models/armor/adamantium_layer_1.png";
        
        }
        if(stack.getItem() == ItemMod.topaze_leggings)
        {
            return Reference.MOD_ID + ":textures/models/armor/topaze_layer_2.png";
        }
       
        else if(stack.getItem() == ItemMod.topaze_helmet || stack.getItem() == ItemMod.topaze_chestplate || stack.getItem() == ItemMod.topaze_boots)
        {
            return Reference.MOD_ID + ":textures/models/armor/topaze_layer_1.png";
        
        }
            
        if(stack.getItem() == ItemMod.emerald_leggings)
           {
            return Reference.MOD_ID + ":textures/models/armor/emerald_layer_2.png";
           }
           
        else if(stack.getItem() == ItemMod.emerald_helmet || stack.getItem() == ItemMod.emerald_chestplate || stack.getItem() == ItemMod.emerald_boots)
            {
              return Reference.MOD_ID + ":textures/models/armor/emerald_layer_1.png";
            
            }


        
        
        
        
        return null;
    }
   
    
    


    @SubscribeEvent
    public void livingUpdate(LivingUpdateEvent event)
    {
    	
    	if (!event.entityLiving.worldObj.isRemote)
    	{
    		if (event.entityLiving instanceof EntityPlayer)
    		{
    			EntityPlayer player = (EntityPlayer) event.entityLiving;
    			
    			if (player.getEquipmentInSlot(3) != null) {
    			
    				if (this.getArmorMaterial() != ItemMod.thayliumA) {
    					
    					player.capabilities.allowFlying = false;
    					player.capabilities.isFlying = false;
    					
    				}
    	
    			}
    				
    			

}
}
    	
    }
    
    
    public void onArmorTick(World world, EntityPlayer player, ItemStack itemStack)
    {
    	if (itemStack.getItem() == ItemMod.thaylium_boots) {
    		
    		player.addPotionEffect(new PotionEffect(Potion.damageBoost.id, 1, 1));
    		player.addPotionEffect(new PotionEffect(Potion.moveSpeed.id, 1, 1));
    		player.addPotionEffect(new PotionEffect(Potion.nightVision.id, 1, 1));
    		player.addPotionEffect(new PotionEffect(Potion.digSpeed.id, 1, 3));
    		player.addPotionEffect(new PotionEffect(Potion.regeneration.id, 1, 2));
    		player.addPotionEffect(new PotionEffect(Potion.field_76444_x.id, 1, 8));
    		player.addPotionEffect(new PotionEffect(Potion.fireResistance.id, 1, 1));
    		
    	}
    	
    	if (itemStack.getItem() == ItemMod.thaylium_leggings) {
    		
    		player.addPotionEffect(new PotionEffect(Potion.damageBoost.id, 1, 1));
    		player.addPotionEffect(new PotionEffect(Potion.moveSpeed.id, 1, 1));
    		player.addPotionEffect(new PotionEffect(Potion.nightVision.id, 1, 1));
    		player.addPotionEffect(new PotionEffect(Potion.digSpeed.id, 1, 3));
    		player.addPotionEffect(new PotionEffect(Potion.regeneration.id, 1, 2));
    		player.addPotionEffect(new PotionEffect(Potion.field_76444_x.id, 1, 8));
    		player.addPotionEffect(new PotionEffect(Potion.fireResistance.id, 1, 1));
    		
    	}
    	
    	if (itemStack.getItem() == ItemMod.thaylium_chestplate) {
    		
    		player.addPotionEffect(new PotionEffect(Potion.damageBoost.id, 1, 1));
    		player.addPotionEffect(new PotionEffect(Potion.moveSpeed.id, 1, 1));
    		player.addPotionEffect(new PotionEffect(Potion.nightVision.id, 1, 1));
    		player.addPotionEffect(new PotionEffect(Potion.digSpeed.id, 1, 3));
    		player.addPotionEffect(new PotionEffect(Potion.regeneration.id, 1, 2));
    		player.addPotionEffect(new PotionEffect(Potion.field_76444_x.id, 1, 8));
    		player.addPotionEffect(new PotionEffect(Potion.fireResistance.id, 1, 1));
    		
    	}
    	
    	if (itemStack.getItem() == ItemMod.thaylium_helmet) {
    		
    		player.addPotionEffect(new PotionEffect(Potion.damageBoost.id, 1, 1));
    		player.addPotionEffect(new PotionEffect(Potion.moveSpeed.id, 1, 1));
    		player.addPotionEffect(new PotionEffect(Potion.nightVision.id, 1, 1));
    		player.addPotionEffect(new PotionEffect(Potion.fireResistance.id, 1, 1));
    		player.addPotionEffect(new PotionEffect(Potion.digSpeed.id, 1, 3));
    		player.addPotionEffect(new PotionEffect(Potion.regeneration.id, 1, 2));
    		player.addPotionEffect(new PotionEffect(Potion.field_76444_x.id, 1, 8));
    		
    		
    	}
    	
    	
    	if (itemStack.getItem() == ItemMod.luvasite_helmet) {	
    		player.addPotionEffect(new PotionEffect(Potion.nightVision.id, 1, 1));	
    	}
    	if (itemStack.getItem() == ItemMod.luvasite_chestplate) {	
    		player.addPotionEffect(new PotionEffect(Potion.nightVision.id, 1, 1));	
    	}
    	if (itemStack.getItem() == ItemMod.luvasite_leggings) {	
    		player.addPotionEffect(new PotionEffect(Potion.nightVision.id, 1, 1));	
    	}
    	if (itemStack.getItem() == ItemMod.luvasite_boots) {	
    		player.addPotionEffect(new PotionEffect(Potion.nightVision.id, 1, 1));	
    	}
    	
    	
    	if (itemStack.getItem() == ItemMod.adamantium_helmet) {	
    		player.addPotionEffect(new PotionEffect(Potion.damageBoost.id, 1, 1));	
    	}
    	if (itemStack.getItem() == ItemMod.adamantium_chestplate) {	
    		player.addPotionEffect(new PotionEffect(Potion.damageBoost.id, 1, 1));	
    	}
    	if (itemStack.getItem() == ItemMod.adamantium_leggings) {	
    		player.addPotionEffect(new PotionEffect(Potion.damageBoost.id, 1, 1));	
    	}
    	if (itemStack.getItem() == ItemMod.adamantium_boots) {	
    		player.addPotionEffect(new PotionEffect(Potion.damageBoost.id, 1, 1));	
    	}
    	
    	
    	if (itemStack.getItem() == ItemMod.topaze_helmet) {	
    		player.addPotionEffect(new PotionEffect(Potion.fireResistance.id, 1, 1));	
    	}
    	if (itemStack.getItem() == ItemMod.topaze_chestplate) {	
    		player.addPotionEffect(new PotionEffect(Potion.fireResistance.id, 1, 1));	
    	}
    	if (itemStack.getItem() == ItemMod.topaze_leggings) {	
    		player.addPotionEffect(new PotionEffect(Potion.fireResistance.id, 1, 1));	
    	}
    	if (itemStack.getItem() == ItemMod.topaze_boots) {	
    		player.addPotionEffect(new PotionEffect(Potion.fireResistance.id, 1, 1));	
    	}
    	
    	
    	if (itemStack.getItem() == ItemMod.rubis_helmet) {	
    		player.addPotionEffect(new PotionEffect(Potion.regeneration.id, 1, 1));	
    	}
    	if (itemStack.getItem() == ItemMod.rubis_chestplate) {	
    		player.addPotionEffect(new PotionEffect(Potion.regeneration.id, 1, 1));	
    	}
    	if (itemStack.getItem() == ItemMod.rubis_leggings) {	
    		player.addPotionEffect(new PotionEffect(Potion.regeneration.id, 1, 1));	
    	}
    	if (itemStack.getItem() == ItemMod.rubis_boots) {	
    		player.addPotionEffect(new PotionEffect(Potion.regeneration.id, 1, 1));	
    	}
    	
    	
    	if (itemStack.getItem() == ItemMod.saphir_helmet) {	
    		player.addPotionEffect(new PotionEffect(Potion.moveSpeed.id, 1, 1));	
    	}
    	if (itemStack.getItem() == ItemMod.saphir_chestplate) {	
    		player.addPotionEffect(new PotionEffect(Potion.moveSpeed.id, 1, 1));	
    	}
    	if (itemStack.getItem() == ItemMod.saphir_leggings) {	
    		player.addPotionEffect(new PotionEffect(Potion.moveSpeed.id, 1, 1));	
    	}
    	if (itemStack.getItem() == ItemMod.saphir_boots) {	
    		player.addPotionEffect(new PotionEffect(Potion.moveSpeed.id, 1, 1));	
    	}
    	
    	
    	if (itemStack.getItem() == ItemMod.citrine_helmet) {	
    		player.addPotionEffect(new PotionEffect(Potion.digSpeed.id, 1, 1));	
    	}
    	if (itemStack.getItem() == ItemMod.citrine_chestplate) {	
    		player.addPotionEffect(new PotionEffect(Potion.digSpeed.id, 1, 1));	
    	}
    	if (itemStack.getItem() == ItemMod.citrine_leggings) {	
    		player.addPotionEffect(new PotionEffect(Potion.digSpeed.id, 1, 1));	
    	}
    	if (itemStack.getItem() == ItemMod.citrine_boots) {	
    		player.addPotionEffect(new PotionEffect(Potion.digSpeed.id, 1, 1));	
    	}
    }
}
