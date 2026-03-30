package fr.mod.luvastv.blocks;


import java.util.Random;


import net.minecraft.entity.passive.EntitySquid;

import net.minecraft.init.Blocks;

import net.minecraft.item.ItemStack;

import net.minecraftforge.event.entity.living.LivingDropsEvent;

import net.minecraftforge.event.world.BlockEvent;

import net.minecraftforge.event.world.BlockEvent.HarvestDropsEvent;




import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import fr.mod.luvastv.init.ItemMod;


public class DropStrawberrySeed {


          public static double rand;

          public Random r = new Random();


          @SubscribeEvent

          public void onBlockDestroyed(HarvestDropsEvent event) {


        		  		event.drops.add(new ItemStack (ItemMod.strawberry_seed));

        		  	
        		  		
        	  }

          }

                  

