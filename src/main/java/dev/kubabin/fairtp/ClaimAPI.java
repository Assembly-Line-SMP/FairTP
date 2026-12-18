package dev.kubabin.fairtp;

import net.minecraft.server.level.ServerLevel;

public abstract class ClaimAPI {
    boolean isClaimed(ServerLevel level, int x, int z) {
        return false;
    }

    // Check if the claim API is available (e.g., if the mod is loaded)
    static boolean isAvailable() {
        return false;
    }
}
