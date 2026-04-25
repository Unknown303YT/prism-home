package com.riverstone.unknown303.prism_home;

import org.bukkit.Bukkit;
import org.bukkit.Location;

public record StoredLocation(String world, double x, double y, double z, float yaw, float pitch) {
    public static StoredLocation fromBukkit(Location location) {
        return new StoredLocation(
                location.getWorld().getName(),
                location.getX(), location.getY(), location.getZ(),
                location.getYaw(), location.getPitch()
        );
    }

    public static Location toBukkit(StoredLocation location) {
        return new Location(
                Bukkit.getWorld(location.world()),
                location.x(), location.y(), location.z(),
                location.yaw(), location.pitch()
        );
    }
}
