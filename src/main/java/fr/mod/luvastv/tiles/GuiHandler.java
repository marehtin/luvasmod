package fr.mod.luvastv.tiles;

import cpw.mods.fml.common.network.IGuiHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

public class GuiHandler implements IGuiHandler {

	@Override
	public Object getServerGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
		
		TileEntity tilethayliumfurnace = world.getTileEntity(x, y, z);
		if(tilethayliumfurnace instanceof TileThayliumFurnace)
		{
			
		}
		return null;
	}

	@Override
	public Object getClientGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
		
		TileEntity tilethayliumfurnace = world.getTileEntity(x, y, z);
		if(tilethayliumfurnace instanceof TileThayliumFurnace)
		{
		}
		return null;
	}

}
