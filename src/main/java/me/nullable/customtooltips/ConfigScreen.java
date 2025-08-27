package me.nullable.customtooltips;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import dev.isxander.yacl3.api.ConfigCategory;
import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.YetAnotherConfigLib;
import dev.isxander.yacl3.api.controller.EnumControllerBuilder;
import dev.isxander.yacl3.api.controller.IntegerFieldControllerBuilder;
import net.minecraft.text.Text;

public class ConfigScreen implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        ConfigCategory.Builder main = ConfigCategory.createBuilder()
                .name(Text.translatable("customtooltips.main"));

        main.option(Option.<CustomTooltips.Mode>createBuilder()
                .name(Text.translatable("customtooltips.mode"))
                .binding(CustomTooltips.Mode.DISABLED, () -> Config.HANDLER.instance().mode, val -> Config.HANDLER.instance().mode = val)
                .controller(opt -> EnumControllerBuilder.create(opt)
                        .enumClass(CustomTooltips.Mode.class))
                .build()
        );

        main.option(Option.<Integer>createBuilder()
                .name(Text.translatable("customtooltips.paddingX"))
                .binding(0, () -> Config.HANDLER.instance().paddingX, val -> Config.HANDLER.instance().paddingX = val)
                .controller(IntegerFieldControllerBuilder::create)
                .build()
        );

        main.option(Option.<Integer>createBuilder()
                .name(Text.translatable("customtooltips.paddingY"))
                .binding(0, () -> Config.HANDLER.instance().paddingY, val -> Config.HANDLER.instance().paddingY = val)
                .controller(IntegerFieldControllerBuilder::create)
                .build()
        );

        return parent -> YetAnotherConfigLib.createBuilder()
                .save(Config.HANDLER::save)
                .title(Text.translatable("customtooltips.settings"))
                .category(main.build())
                .build()
                .generateScreen(parent);
    }
}
