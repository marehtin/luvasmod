package fr.mod.luvastv.blocks;

import java.util.Random;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import fr.mod.luvastv.init.BlockMod;
import fr.mod.luvastv.init.ItemMod;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class BlockBasic extends Block {

	public BlockBasic(Material p_i45394_1_) {
		super(p_i45394_1_);
	
	}

    public boolean isOpaqueCube()
    {
        return false;
    }
	
    public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_)
    {
        return this == BlockMod.cherrywood ? ItemMod.cherry : Item.getItemFromBlock(this);    	
    }
    
}
