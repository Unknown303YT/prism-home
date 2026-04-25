package com.riverstone.unknown303.prism_home;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.plugin.java.JavaPlugin;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.UUID;
import java.util.logging.Level;

public class LocationRepository {
    private final JavaPlugin plugin;
    private final DatabaseManager manager;

    public LocationRepository(JavaPlugin plugin, DatabaseManager manager) {
        this.plugin = plugin;
        this.manager = manager;
    }

    private void async(Runnable r) {
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> r.run());
    }

    public void saveHomeLocation(UUID uuid, Location loc) {
        StoredLocation location = StoredLocation.fromBukkit(loc);

        async(() -> {
            try (PreparedStatement statement = manager.getConnection().prepareStatement(
                    "REPLACE INTO player_locations (uuid, world, x, y, z, yaw, pitch) VALUES (?, ?, ?, ?, ?, ?, ?)")) {
                statement.setString(1, uuid.toString());
                statement.setString(2, location.world());
                statement.setString(3, String.valueOf(location.x()));
                statement.setString(4, String.valueOf(location.y()));
                statement.setString(5, String.valueOf(location.z()));
                statement.setString(6, String.valueOf(location.yaw()));
                statement.setString(7, String.valueOf(location.pitch()));
                statement.executeUpdate();
            } catch (SQLException e) {
                plugin.getLogger().log(Level.WARNING, e.toString());
            }
        });
    }
}
