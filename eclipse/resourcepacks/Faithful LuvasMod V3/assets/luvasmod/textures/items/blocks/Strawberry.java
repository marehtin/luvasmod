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
 
public class Strawberry extends BlockBush
{
public Strawberry() 
{
super(Material.plants);
this.setStepSound(soundTypeGrass); 
this.setTickRandomly(true); 
this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F); 
}
 

public boolean canPlaceBlockAt(World world, int x, int y, int z)
{
    return super.canPlaceBlockAt(world, x, y, z) && world.getBlock(x, y - 1, z).canSustainPlant(world, x, y - 1, x, ForgeDirection.UP, this);
}

protected boolean canPlaceBlockOn(Block ground)
{
return ground == Blocks.grass || ground == Blocks.dirt || ground == Blocks.farmland;
}

public boolean isOpaqueCube()
{
    return false;
}



 
protected void makeBerry(World world, int x, int y, int z)
{
if (this == BlockMod.strawberry)
{
world.setBlock(x, y, z, BlockMod.strawberry1);
}
}
public void onBlockHarvested(World world,int x, int y, int z, int p_149681_5_, EntityPlayer player)
{
	this.captureDrops(blockConstructorCalled);
	player.dropItem(ItemMod.strawberry_seed, 1);
if (this == BlockMod.strawberry1)
{

	player.dropItem(ItemMod.fraise, 1);
	player.dropItem(ItemMod.strawberry_seed, 1);
	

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
if (this == BlockMod.strawberry)
{
makeBerry(world, x, y, z);
}
}
}
}
}