package de.kobyakov.vads_smartphones.client.registry

import de.kobyakov.vads_smartphones.VadsSmartphones.LOGGER
import de.kobyakov.vads_smartphones.VadsSmartphones.MOD_ID
import de.kobyakov.vads_smartphones.client.gui.layout.CustomizableScrollableLayout
import de.kobyakov.vads_smartphones.util.VadsSmartphonesRegistries
import de.kobyakov.vads_smartphones.util.phone.PhoneApplication
import de.kobyakov.vads_smartphones.util.phone.VadsSmartphonesDefaultPhoneApplications.HOME_SCREEN
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap
import net.minecraft.client.gui.layouts.Layout
import java.util.function.Supplier

object VadsSmarphonesClientPhoneApplicationRegistry {

    private val LAYOUT_FACTORIES: MutableMap<PhoneApplication, Supplier<Layout>> = Reference2ObjectOpenHashMap()

    fun register(entry: PhoneApplication, factory: Supplier<Layout>) {
        if (LAYOUT_FACTORIES.putIfAbsent(entry, factory) != null) {
            throw IllegalStateException(
                "Duplicate Layout registered for: " + VadsSmartphonesRegistries.PHONE_APPLICATION_REGISTRY.getKey(
                    entry
                )
            );
        }
    }

    fun createLayout(entry: PhoneApplication): Layout? {
        val factory = LAYOUT_FACTORIES.get(entry)
        return factory?.get();
    }

    fun initialize() {
        LOGGER.info("Registering Layouts associated to PhoneApplication for $MOD_ID")
        // Initialize here
        //example
        register(HOME_SCREEN, {
            CustomizableScrollableLayout.builder()


                .build()
        }
        )
    }
}