package team.cagayakegirls.mafglib.utils;

import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.fml.loading.FMLPaths;
import net.minecraftforge.forgespi.language.IModInfo;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

public class ModPlatform
{
    public static boolean isModLoaded(String modId)
    {
        return ModList.get().isLoaded(modId);
    }

    public static Path getConfigDir()
    {
        return FMLPaths.CONFIGDIR.get();
    }

    public static Path getGameDir()
    {
        return FMLPaths.GAMEDIR.get();
    }

    public static List<IModInfo> getAllMods()
    {
        return ModList.get().getMods();
    }

    public static Optional<? extends ModContainer> getModContainer(String modId)
    {
        return ModList.get().getModContainerById(modId);
    }

    public static boolean isDevelopmentEnvironment()
    {
        return !FMLLoader.isProduction();
    }
}
