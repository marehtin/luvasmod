package fr.mod.luvastv.potion;



import java.awt.Color;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.Potion;
 
public class FlyingPotion extends Potion{
    public FlyingPotion(int id, boolean isBadEffectOrNot, int color, String name) {
        super(id, isBadEffectOrNot, color);
        this.setPotionName("potion." + name);
    }

    @Override
    public FlyingPotion setIconIndex(int x, int y) 
    {
        super.setIconIndex(x, y);
        return this;
    }
  
    
    public static FlyingPotion flyingEffect;
public static int flyingEffectID;


public static void loadEffects()
{
	  flyingEffect = new FlyingPotion(flyingEffectID, true, Color.red.getRGB(), "flying").setIconIndex(4, 2);
}

public static void Register() {
	FlyingPotion.potionTypes[flyingEffect.getId()] = flyingEffect;
}


@Override
public void performEffect(EntityLivingBase lb, int ticksLeft) {
	if(this.id == flyingEffect.id && lb instanceof EntityPlayer) {
		if(ticksLeft == 1) {
			((EntityPlayer)lb).capabilities.allowFlying = true;
			System.out.println("If: "+ticksLeft);
		}
		else {
			((EntityPlayer)lb).capabilities.allowFlying = false;
			((EntityPlayer)lb).capabilities.isFlying = false;
			System.out.println("Else: "+ticksLeft);
		}
		System.out.println("N: "+ticksLeft);
	}
    }

@Override
public boolean isReady(int par1, int par2) {
	return this.id == flyingEffect.id;
}

@Override
@SideOnly(Side.CLIENT)
public boolean hasStatusIcon() {
    return false;
}


}