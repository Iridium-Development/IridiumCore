package com.iridium.iridiumcore.gui;

import com.iridium.iridiumcore.IridiumCore;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

final class PreviousInventory {

    private PreviousInventory() {
    }

    /**
     * Only our own GUIs can safely be reopened. Other plugins stop tracking their menus once they are closed,
     * so reopening one would let players take the items out of it.
     *
     * @return The GUI inventory the player currently has open, or null if there isn't one
     */
    static Inventory of(Player player) {
        if (player == null) return null;
        Inventory inventory = IridiumCore.getInstance().getIridiumInventory().getTopInventory(player);
        return inventory != null && inventory.getHolder() instanceof GUI ? inventory : null;
    }
}
