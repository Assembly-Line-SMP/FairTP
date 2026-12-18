package dev.kubabin.fairtp;

import net.minecraft.server.level.ServerLevel;
import net.neoforged.fml.ModList;
import xaero.pac.common.claims.player.api.IPlayerChunkClaimAPI;
import xaero.pac.common.server.api.OpenPACServerAPI;

public class OpacAPI extends ClaimAPI {

    @Override
    public boolean isClaimed(ServerLevel level, int x, int z) {
        IPlayerChunkClaimAPI claim = OpenPACServerAPI.get(level.getServer()).getServerClaimsManager().get(
                level.dimension().location(), x >> 4, z >> 4);
        return claim != null;
    }

    public static boolean isAvailable() {
        return ModList.get().isLoaded("openpartiesandclaims");
    }
}
