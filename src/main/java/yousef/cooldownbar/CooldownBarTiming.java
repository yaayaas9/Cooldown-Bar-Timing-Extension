package yousef.cooldownbar;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import org.geysermc.event.subscribe.Subscribe;
import org.geysermc.geyser.api.event.lifecycle.GeyserDefineResourcePacksEvent;
import org.geysermc.geyser.api.extension.Extension;
import org.geysermc.geyser.api.pack.PackCodec;
import org.geysermc.geyser.api.pack.ResourcePack;
import org.geysermc.geyser.api.pack.exception.ResourcePackException;

/** Gives Bedrock players a pack that draws Geyser's attack cooldown bar closer to Java's timing. */
public final class CooldownBarTiming implements Extension {
    private static final String PACK = "cooldown.mcpack";

    /** Geyser puts its own pack below normal packs, so this one's bar is the one that shows. */
    @Subscribe
    public void onPacks(GeyserDefineResourcePacksEvent event) {
        try {
            event.register(ResourcePack.create(PackCodec.path(unpack())));
        } catch (ResourcePackException e) {
            if (e.cause() == ResourcePackException.Cause.DUPLICATE) {
                logger().warning("The cooldown bar pack is also in Geyser's packs folder. It can be removed there, this extension brings its own.");
            } else {
                logger().error("Could not add the cooldown bar pack", e);
            }
        } catch (IOException e) {
            logger().error("Could not unpack the cooldown bar pack", e);
        }
    }

    private Path unpack() throws IOException {
        Path file = dataFolder().resolve(PACK);
        try (InputStream in = CooldownBarTiming.class.getResourceAsStream("/" + PACK)) {
            if (in == null) {
                throw new IOException(PACK + " is missing from the extension");
            }
            byte[] pack = in.readAllBytes();
            if (!Files.exists(file) || !Arrays.equals(pack, Files.readAllBytes(file))) {
                Files.createDirectories(file.getParent());
                Files.write(file, pack);
            }
        }
        return file;
    }
}
