package fr.mod.luvastv.blocks;
 
import java.util.Random;

import fr.mod.luvastv.init.BlockMod;
import fr.mod.luvastv.init.ItemMod;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;
 
public class CherryWood extends Block
{
public CherryWood() 
{
super(Material.plants);
this.setStepSound(soundTypeGrass); 
this.setTickRandomly(true); 
this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F); 
}
 

 
protected boolean canPlaceBlockOn(Block ground)
{
return ground == Blocks.farmland;
}
public boolean isOpaqueCube()
{
    return false;
}
public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player, int par6, float par7, float par8, float par9) {
if (this == BlockMod.cherryleaves)
{
world.setBlock(x, y, z , BlockMod.cherrywood);
dropBlockAsItem(world, x, y, z, new ItemStack(ItemMod.cherry, 1));
}
return null == null;
}
 
protected void dropBerry(World world, int x, int y, int z)
{
if (this == BlockMod.cherrywood || this == BlockMod.cherryleaves)
{
dropBlockAsItem(world, x, y, z, new ItemStack(ItemMod.cherry, 1));
}
}
 
protected void makeBerry(World world, int x, int y, int z)
{
if (this == BlockMod.cherrywood)
{
world.setBlock(x, y, z, BlockMod.cherryleaves);
}
}
public void onBlockHarvested(World world,int x, int y, int z, int p_149681_5_, EntityPlayer player)
{
	this.captureDrops(blockConstructorCalled);
	player.dropItem(ItemMod.cherryseed, 1);
if (this == BlockMod.cherryleaves)
{

	player.dropItem(ItemMod.cherry, 1);
	player.dropItem(ItemMod.cherryseed, 1);
	

}
}
public void updateTick(World world, int x, int y, int z, Random rand)
{
super.updateTick(world, x, y, z, rand);
int i = 1;
 
if (i < 20)
{
if (rand.nextInt((int)(5.0F) + 1) == 0)
{
if (this == BlockMod.cherrywood)
{
makeBerry(world, x, y, z);
}
}
}
}
}