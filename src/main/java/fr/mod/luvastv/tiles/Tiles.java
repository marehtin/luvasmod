 package fr.mod.luvastv.tiles;
 import cpw.mods.fml.common.registry.GameRegistry;
 
 public class Tiles
 {
   public static void init()
   {
    GameRegistry.registerTileEntityWithAlternatives(TileThayliumFurnace.class, "luvastv:thayliumfurnace", new String[0]);
   }
 }
