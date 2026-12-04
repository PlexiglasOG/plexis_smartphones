package de.kobyakov.vads_smartphones.client.registry

import de.kobyakov.vads_smartphones.VadsSmartphones.LOGGER
import de.kobyakov.vads_smartphones.VadsSmartphones.MOD_ID
import de.kobyakov.vads_smartphones.client.gui.phone.applications.createCustomizableScrollBarForHomescreen
import de.kobyakov.vads_smartphones.util.VadsSmartphonesRegistries
import de.kobyakov.vads_smartphones.util.phone.PhoneApplication
import de.kobyakov.vads_smartphones.util.phone.VadsSmartphonesDefaultPhoneApplications.HOME_SCREEN
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.layouts.Layout
import net.minecraft.client.gui.layouts.LayoutElement

object VadsSmarphonesClientPhoneApplicationRegistry {

    private val LAYOUT_FACTORIES: MutableMap<PhoneApplication, (minecraft: Minecraft?, layoutElements: List<LayoutElement>?, maxWidth: Int?, maxHeight: Int?) -> Layout> =
        Reference2ObjectOpenHashMap()

    /**
     * Register the factory under the Instance of an already registered
     */
    fun register(
        entry: PhoneApplication,
        factory: (minecraft: Minecraft?, layoutElements: List<LayoutElement>?, maxWidth: Int?, maxHeight: Int?) -> Layout
        //TODO: Add LayoutElementsFactory with PhoneScreen -> List<LayoutElement>?
    ) {
        if (!VadsSmartphonesRegistries.PHONE_APPLICATION_REGISTRY.contains(entry)) {
            throw IllegalStateException("The application instance must be registered.")
        }
        if (LAYOUT_FACTORIES.putIfAbsent(entry, factory) != null) {
            throw IllegalStateException(
                "Duplicate Layout registered for: " + VadsSmartphonesRegistries.PHONE_APPLICATION_REGISTRY.getKey(
                    entry
                )
            );
        }
    }

    /**
     *  Get the factory method based on the PhoneApplicationType. May return null
     */
    fun getFactoryMethod(application: PhoneApplication): ((minecraft: Minecraft?, layoutElements: List<LayoutElement>?, maxWidth: Int?, maxHeight: Int?) -> Layout)? {
        return LAYOUT_FACTORIES[application]
    }

    fun initialize() {
        LOGGER.info("Registering Layouts associated to PhoneApplication for $MOD_ID")
        // Note to self: Initialize here
        register(HOME_SCREEN) { minecraft, layoutElements, maxWidth, maxHeight ->
            createCustomizableScrollBarForHomescreen(
                minecraft!!,
                layoutElements!![0] as Layout,
                maxWidth!!,
                maxHeight!!
            )
        }
    }

    /**
     *  Extension function to execute the LayoutFactory
     */
    fun ((minecraft: Minecraft?, layoutElements: List<LayoutElement>?, maxWidth: Int?, maxHeight: Int?) -> Layout).create(
        minecraft: Minecraft?,
        layoutElements: List<LayoutElement>?,
        maxWidth: Int?,
        maxHeight: Int?
    ): Layout {
        return this(minecraft, layoutElements, maxWidth, maxHeight)
    }
}