package fr.mod.luvastv.items;

import fr.mod.luvastv.init.BlockMod;
import fr.mod.luvastv.init.ItemMod;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemSeedFood;
import net.minecraft.item.ItemStack;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.EnumPlantType;
import net.minecraftforge.common.IPlantable;
import net.minecraftforge.common.util.ForgeDirection;

public class Seed extends Item implements IPlantable{

	 public Seed(float p_i45351_2_, Block p_i45351_3_, Block p_i45351_4_)
	    {

	    }

	    /**
	     * Callback for item usage. If the item does something special on right clicking, he will have one of those. Return
	     * True if something happen and false if it don't. This is for ITEMS, not BLOCKS
	     */
	    public boolean onItemUse(ItemStack p_77648_1_, EntityPlayer p_77648_2_, World p_77648_3_, int p_77648_4_, int p_77648_5_, int p_77648_6_, int p_77648_7_, float p_77648_8_, float p_77648_9_, float p_77648_10_)
	    {
	        if (p_77648_7_ != 1)
	        {
	            return false;
	        }
	        else if (p_77648_2_.canPlayerEdit(p_77648_4_, p_77648_5_, p_77648_6_, p_77648_7_, p_77648_1_) && p_77648_2_.canPlayerEdit(p_77648_4_, p_77648_5_ + 1, p_77648_6_, p_77648_7_, p_77648_1_))
	        {
	            if (p_77648_3_.getBlock(p_77648_4_, p_77648_5_, p_77648_6_).canSustainPlant(p_77648_3_, p_77648_4_, p_77648_5_, p_77648_6_, ForgeDirection.UP, this) && p_77648_3_.isAirBlock(p_77648_4_, p_77648_5_ + 1, p_77648_6_))
	            {
	            	 --p_77648_1_.stackSize;
	            	 
	            	if (p_77648_1_.getItem() == ItemMod.strawberry_seed) {
	            		  p_77648_3_.setBlock(p_77648_4_, p_77648_5_ + 1, p_77648_6_, BlockMod.strawberry);
	   	               
	            	}
	            	
	            	if (p_77648_1_.getItem() == ItemMod.cherryseed) {
	            		  p_77648_3_.setBlock(p_77648_4_, p_77648_5_ + 1, p_77648_6_, BlockMod.cherrywood);
	   	               
	            	}
	            	
	            	if (p_77648_1_.getItem() == ItemMod.blueberry_seed) {
	            		  p_77648_3_.setBlock(p_77648_4_, p_77648_5_ + 1, p_77648_6_, BlockMod.blueberry_bush);
	   	               
	            	}
	              
	                return true;
	            }
	            else
	            {
	                return false;
	            }
	        }
	        else
	        {
	            return false;
	        }
	    }

	    @Override
	    public EnumPlantType getPlantType(IBlockAccess world, int x, int y, int z)
	    {
	        return EnumPlantType.Crop;
	    }

	    @Override
	    public Block getPlant(IBlockAccess world, int x, int y, int z)
	    {
	        return BlockMod.strawberry;
	    }

	    @Override
	    public int getPlantMetadata(IBlockAccess world, int x, int y, int z)
	    {
	        return 0;
	    }
	}


	

