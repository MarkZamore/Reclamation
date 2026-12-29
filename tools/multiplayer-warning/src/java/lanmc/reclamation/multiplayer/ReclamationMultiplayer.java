package lanmc.reclamation.multiplayer;

import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.multiplayer.SafetyScreen;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod("reclamation_multiplayer")
public final class ReclamationMultiplayer {
    @Mod.EventBusSubscriber(modid = "reclamation_multiplayer", value = Dist.CLIENT)
    public static final class Client {
        @SubscribeEvent
        public static void openMultiplayer(ScreenEvent.Opening event) {
            if (event.getNewScreen() instanceof SafetyScreen && event.getCurrentScreen() != null) {
                event.setNewScreen(new JoinMultiplayerScreen(event.getCurrentScreen()));
            }
        }
    }
}
