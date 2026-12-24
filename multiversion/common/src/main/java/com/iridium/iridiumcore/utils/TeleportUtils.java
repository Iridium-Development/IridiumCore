package com.iridium.iridiumcore.utils;

import org.bukkit.Location;
import org.bukkit.entity.Entity;

import java.lang.reflect.Method;
import java.util.concurrent.CompletableFuture;

public class TeleportUtils {

    private static final Method PAPER_TELEPORT_ASYNC = PaperMethods.find(Entity.class, "teleportAsync", Location.class);

    /**
     * Teleports an entity, loading the destination chunk without blocking on Paper.
     *
     * @return If the entity was teleported
     */
    public static CompletableFuture<Boolean> teleportAsync(Entity entity, Location location) {
        // Teleporting synchronously throws a clear error when the world isn't loaded, teleportAsync fails silently
        if (PAPER_TELEPORT_ASYNC != null && location.getWorld() != null) return PaperMethods.invoke(PAPER_TELEPORT_ASYNC, entity, location);
        return CompletableFuture.completedFuture(entity.teleport(location));
    }
}
