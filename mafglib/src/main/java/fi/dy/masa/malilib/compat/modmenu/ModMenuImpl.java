package fi.dy.masa.malilib.compat.modmenu;

import fi.dy.masa.malilib.MaLiLibConfigGui;
import net.minecraft.client.gui.screens.Screen;

import java.util.function.Function;

public class ModMenuImpl
{
    public Function<Screen, Screen> getConfigScreenFactory()
    {
        return (screen) -> {
            MaLiLibConfigGui gui = new MaLiLibConfigGui();
            gui.setParent(screen);
            return gui;
        };
    }
}
