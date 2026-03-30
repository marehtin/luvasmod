package fr.mod.luvastv.blocks;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;

public class LightBlock extends Block{

	public LightBlock(Material p_i45394_1_) {
		super(p_i45394_1_);

	}

    public boolean isOpaqueCube()
    {
    return false;
    }
     
    public boolean renderAsNormalBlock()
    {
    return true;
    }
}
