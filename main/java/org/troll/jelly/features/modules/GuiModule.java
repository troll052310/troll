package org.troll.jelly.features.modules;

import org.troll.jelly.JellyV1;
import org.troll.jelly.features.Module;
import org.troll.jelly.features.gui.ClickGui;

import static com.nimbusds.openid.connect.sdk.assurance.claims.ISO3166_1Alpha2CountryCode.MC;
import static net.minecraft.client.realms.task.LongRunningTask.setScreen;

public class GuiModule extends Module {
    public GuiModule() {
        super("gui", "gui", Category.CLIENT);
    }

    @Override
    public void onEnable() {
        if (JellyV1.nullCheck()) return;
        JellyV1.getMC().setScreen(new ClickGui());
        setEnabled(false);
    }

}
