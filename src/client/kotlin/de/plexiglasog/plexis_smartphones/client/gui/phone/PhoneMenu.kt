package de.plexiglasog.plexis_smartphones.client.gui.phone

import de.plexiglasog.plexis_smartphones.client.gui.PHONE_MENU
import de.plexiglasog.plexis_smartphones.client.util.phone.ClientPhoneProfile
import net.minecraft.world.Container
import net.minecraft.world.entity.player.Inventory
import net.minecraft.world.entity.player.Player
import net.minecraft.world.inventory.AbstractContainerMenu
import net.minecraft.world.item.ItemStack

class PhoneMenu(
    containerId: Int,
    inv: Inventory,
    val profile: ClientPhoneProfile
) : AbstractContainerMenu(PHONE_MENU, containerId) {
    //Initialize field from constructor
    val inventory: Container = inv

    override fun quickMoveStack(
        player: Player,
        slotIndex: Int
    ): ItemStack {
        return slots[slotIndex].item.copy()
    }

    override fun stillValid(player: Player): Boolean = this.inventory.stillValid(player)
}