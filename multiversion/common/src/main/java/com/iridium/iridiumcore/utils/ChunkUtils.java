package com.iridium.iridiumcore.utils;

import org.bukkit.Chunk;
import org.bukkit.World;

import java.lang.reflect.Method;
import java.util.concurrent.CompletableFuture;

public class ChunkUtils {

    private static final Method PAPER_GET_CHUNK_AT_ASYNC = PaperMethods.find(World.class, "getChunkAtAsync", int.class, int.class, boolean.class);

    /**
     * Loads a chunk without blocking on Paper, other servers load it before this returns.
     *
     * @param generate If the chunk should be generated when it doesn't exist yet
     * @return The chunk, or null if it doesn't exist and generate is false
     */
    public static CompletableFuture<Chunk> getChunkAtAsync(World world, int x, int z, boolean generate) {
        if (PAPER_GET_CHUNK_AT_ASYNC != null) return PaperMethods.invoke(PAPER_GET_CHUNK_AT_ASYNC, world, x, z, generate);
        if (!generate && !world.loadChunk(x, z, false)) return CompletableFuture.completedFuture(null);
        return CompletableFuture.completedFuture(world.getChunkAt(x, z));
    }
}
