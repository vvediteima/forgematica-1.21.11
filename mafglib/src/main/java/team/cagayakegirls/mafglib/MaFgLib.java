package team.cagayakegirls.mafglib;

import fi.dy.masa.malilib.MaLiLib;
import net.minecraftforge.fml.common.Mod;

@Mod(MaFgLib.MOD_ID)
public class MaFgLib {
    public static final String MOD_ID = "mafglib";

    public MaFgLib() {
        new MaLiLib().onInitialize();
    }
}
