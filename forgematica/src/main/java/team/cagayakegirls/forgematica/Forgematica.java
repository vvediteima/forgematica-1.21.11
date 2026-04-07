package team.cagayakegirls.forgematica;

import fi.dy.masa.litematica.Litematica;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLLoader;

@Mod(Forgematica.MOD_ID)
public class Forgematica {
    public static final String MOD_ID = "forgematica";

    public Forgematica() {
        if (FMLLoader.getDist().isClient()) {
            new Litematica().onInitialize();
        }
    }
}
