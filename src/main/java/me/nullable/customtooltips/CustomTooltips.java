package me.nullable.customtooltips;

import dev.isxander.yacl3.api.NameableEnum;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.text.Text;

public class CustomTooltips implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Config.HANDLER.load();
    }

    public enum Mode implements NameableEnum {
        DISABLED,
        TOPLEFT,
        TOPRIGHT,
        BOTTOMLEFT,
        BOTTOMRIGHT;

        @Override
        public Text getDisplayName() {
            return Text.translatable("customtooltips.modes." + name().toLowerCase());
        }
    }
}
