package dev.kubabin.fairtp;

import dev.ftb.mods.ftbchunks.api.FTBChunksAPI;
import dev.ftb.mods.ftblibrary.math.ChunkDimPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.fml.ModList;

public class FTBClaimsAPI extends ClaimAPI {
    @Override
    public boolean isClaimed(ServerLevel level, int x, int z) {
        return FTBChunksAPI.api().getManager().getChunk(
                new ChunkDimPos(ResourceKey.create(
                        level.dimension().registryKey(),
                        level.dimension().location()
                ), x >> 4, z >> 4)
        ) != null;
    }

    public static boolean isAvailable() {
        // Implement the logic to check if the FTB Chunks mod is loaded
        // This is a placeholder implementation and should be replaced with actual mod check
        return ModList.get().isLoaded("ftbchunks");
    }
}
