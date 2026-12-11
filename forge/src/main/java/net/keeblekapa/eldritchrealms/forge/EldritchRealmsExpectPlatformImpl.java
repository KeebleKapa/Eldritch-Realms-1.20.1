package net.keeblekapa.eldritchrealms.forge;

import net.keeblekapa.eldritchrealms.EldritchRealmsExpectPlatform;
import net.minecraftforge.fml.loading.FMLPaths;

import java.nio.file.Path;

public class EldritchRealmsExpectPlatformImpl {
    /**
     * This is our actual method to {@link EldritchRealmsExpectPlatform#getConfigDirectory()}.
     */
    public static Path getConfigDirectory() {
        return FMLPaths.CONFIGDIR.get();
    }
}
