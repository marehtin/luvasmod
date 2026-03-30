package fr.mod.luvastv.items;

import fr.mod.luvastv.init.ItemMod;
import fr.mod.luvastv.LuvasMod;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

public class Wings extends Item{

	public Wings () {
		
		this.maxStackSize = 1;
		this.setCreativeTab(LuvasMod.tabLUV);
		
		
		
	}
	
	
	public ItemStack onItemRightClick(ItemStack stack, World world, EntityPlayer player) {
		
		if(stack.getItem() == ItemMod.wings){
				
			player.capabilities.allowFlying = true;
			player.destroyCurrentEquippedItem();
		}		
		
		
		return stack;
		
	}
}
