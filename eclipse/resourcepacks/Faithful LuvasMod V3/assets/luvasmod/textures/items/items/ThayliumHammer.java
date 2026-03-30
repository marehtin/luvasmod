package fr.mod.luvastv.items;


import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class ThayliumHammer extends Pickaxe
{
public ThayliumHammer(ToolMaterial tool)
{
super(tool);
}

public boolean onBlockDestroyed(ItemStack stack, World world, Block block, int x, int y, int z, EntityLivingBase living)
{
if(living instanceof EntityPlayer)
{
for(int x1 = -2; x1 < 3; x1++)
{
for(int y1 = -2; y1 < 3; y1++)
{
for(int z1 = -2; z1 < 3; z1++)
{
if(world.getBlock(x + x1, y + y1, z + z1).getBlockHardness(world, x + x1, y + y1, z + z1) >= 0) {
world.getBlock(x + x1, y + y1, z + z1).harvestBlock(world, (EntityPlayer)living, x + x1, y + y1, z + z1, world.getBlockMetadata(x + x1, y + y1, z + z1));
world.setBlockToAir(x + x1, y + y1, z + z1);
}
}
}
}
}
return super.onBlockDestroyed(stack, world, block, x, y, z, living);
}
}
