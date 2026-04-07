package fi.dy.masa.litematica.compat.modmenu;

import fi.dy.masa.litematica.gui.GuiConfigs;
import net.minecraft.client.gui.screens.Screen;

import java.util.function.Function;

public class ModMenuImpl
{
    public Function<Screen, Screen> getConfigScreenFactory()
    {
        return (screen) -> {
            GuiConfigs gui = new GuiConfigs();
            gui.setParent(screen);
            return gui;
        };
    }
}
