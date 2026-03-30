package fr.mod.luvastv.items;

import fr.mod.luvastv.init.ItemMod;
import fr.mod.luvastv.LuvasMod;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

public class Staff extends Item{

	public Staff () {
		
		setMaxDamage(8);
		this.maxStackSize = 1;
		this.setCreativeTab(LuvasMod.tabLUV);
		
		
		
	}
	
	
	public ItemStack onItemRightClick(ItemStack stack, World world, EntityPlayer player) {
		stack.damageItem(1, player);
		if(stack.getItem() == ItemMod.god_staff) {
			
			player.addPotionEffect(new PotionEffect(1, 12000, 1));
			player.addPotionEffect(new PotionEffect(5, 12000, 1));
			player.addPotionEffect(new PotionEffect(16, 12000, 1));
			player.addPotionEffect(new PotionEffect(3, 12000, 1));
			player.addPotionEffect(new PotionEffect(12, 12000, 1));
			
		}		
		
		
		return stack;
		
	}
}
