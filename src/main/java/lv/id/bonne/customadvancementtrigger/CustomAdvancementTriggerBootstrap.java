package lv.id.bonne.customadvancementtrigger;


import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Objects;

import io.papermc.paper.plugin.bootstrap.BootstrapContext;
import io.papermc.paper.plugin.bootstrap.PluginBootstrap;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;


/**
 * This class loads `custom_advancement_data_pack` from plugin itself.
 */
public class CustomAdvancementTriggerBootstrap implements PluginBootstrap
{
    @Override
    public void bootstrap(BootstrapContext context) {

        context.getLifecycleManager().registerEventHandler(LifecycleEvents.DATAPACK_DISCOVERY.newHandler(event ->
            {
                try
                {
                    URI uri = Objects.requireNonNull(getClass().getResource("/custom_advancement_data_pack")).toURI();
                    event.registrar().discoverPack(uri, "provided");
                }
                catch (URISyntaxException | IOException e)
                {
                    throw new RuntimeException(e);
                }
            }
        ));
    }
}