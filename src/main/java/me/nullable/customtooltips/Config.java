package me.nullable.customtooltips;

import dev.isxander.yacl3.config.v2.api.ConfigClassHandler;
import dev.isxander.yacl3.config.v2.api.SerialEntry;
import dev.isxander.yacl3.config.v2.api.serializer.GsonConfigSerializerBuilder;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.util.Identifier;

public class Config {
    public static ConfigClassHandler<Config> HANDLER = ConfigClassHandler.createBuilder(Config.class)
            .id(Identifier.of("customtooltips", "customtooltips_config"))
            .serializer(config -> GsonConfigSerializerBuilder.create(config)
                    .setPath(FabricLoader.getInstance().getConfigDir().resolve("customtooltips_config.json5"))
                    .setJson5(true)
                    .build())
            .build();

    @SerialEntry
    public CustomTooltips.Mode mode = CustomTooltips.Mode.DISABLED;

    @SerialEntry
    public int paddingX = 0;

    @SerialEntry
    public int paddingY = 0;
}
