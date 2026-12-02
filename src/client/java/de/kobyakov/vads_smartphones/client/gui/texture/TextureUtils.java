package de.kobyakov.vads_smartphones.client.gui.texture;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.Optional;

public class TextureUtils {

    /**
     * Function to get the texture Size of an image based on an identifier
     *
     * @param textureId Identifier of the texture.
     * @return Array of {width, height} of the Texture Image. If not applicable, returns array {0, 0}
     */
    public static int[] getTextureSize(final Identifier textureId) {
        Optional<Resource> resource = Minecraft.getInstance().getResourceManager().getResource(textureId);

        if (resource.isPresent()) {
            try (NativeImage image = NativeImage.read(resource.get().open())) {
                return new int[]{image.getWidth(), image.getHeight()};
            } catch (IOException e) {
                LOGGER.error(e.getMessage());
            }
        }
        return new int[]{0, 0};
    }

    private static final Logger LOGGER = LoggerFactory.getLogger("Vad's Texture Utils");
}
