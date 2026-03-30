package fr.mod.luvastv.world;

import java.util.Random;



import cpw.mods.fml.common.IWorldGenerator;
import fr.mod.luvastv.init.BlockMod;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.feature.WorldGenMinable;

public class WorldGen implements IWorldGenerator
{
    @Override
    public void generate(Random random, int chunkX, int chunkZ, World world, IChunkProvider chunkGenerator, IChunkProvider chunkProvider)
    {
        switch(world.provider.dimensionId)
        {

         
            case 0:
                GenerateOverWorld(world, chunkX * 16, chunkZ * 16, random);
                break;

            case 1:
                GenerateEnd(world, chunkX * 16, chunkZ * 16, random);
                break;
        }
    }
    
    private void addOre(Block block, Block blockSpawn, Random random, World world, int posX, int posZ, int minY, int maxY, int minV, int maxV, int spawnChance)
    {
        for(int i = 0; i < spawnChance; i++)
        {
            int chunkSize = 16;
            int Xpos = posX + random.nextInt(chunkSize);
            int Ypos = minY + random.nextInt(maxY - minY);
            int Zpos = posZ + random.nextInt(chunkSize);
            
            new WorldGenMinable(block, maxV, blockSpawn).generate(world, random, Xpos, Ypos, Zpos);
        }
    }
    


    private void GenerateOverWorld(World world, int i, int j, Random random)
    {
        addOre(BlockMod.luvasite_ore, Blocks.stone, random, world, i, j, 0, 20, 1, 4, 1);
        addOre(BlockMod.adamantium_ore, Blocks.stone, random, world, i, j, 0, 20, 1, 4, 1);
        addOre(BlockMod.topaze_ore, Blocks.stone, random, world, i, j, 0, 20, 1, 5, 2);
        addOre(BlockMod.rubis_ore, Blocks.stone, random, world, i, j, 0, 20, 1, 5, 2);
        addOre(BlockMod.saphir_ore, Blocks.stone, random, world, i, j, 0, 20, 1, 6, 2);
        addOre(BlockMod.citrine_ore, Blocks.stone, random, world, i, j, 0, 20, 1, 8, 3);
        addOre(BlockMod.amethyst_ore, Blocks.stone, random, world, i, j, 0, 20, 1, 8, 3);
        addOre(Blocks.emerald_ore, Blocks.stone, random, world, i, j, 0, 255, 4, 12, 4);
        addOre(Blocks.diamond_ore, Blocks.stone, random, world, i, j, 0, 255, 4, 12, 4);
        addOre(BlockMod.cherrywood, Blocks.leaves, random, world, i, j, 0, 255, 3, 8, 250);
        addOre(BlockMod.cherrywood, Blocks.leaves, random, world, i, j, 0, 255, 3, 8, 250);
        

    }

    private void GenerateEnd(World world, int i, int j, Random random)
    {
        
    }
}