package com.aeltumn.autocraft.helpers;

import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;

import java.util.concurrent.TimeUnit;

public class ScheduleUtil {

    public static class GLOBAL {
        public static void runTask(Plugin plugin, Runnable task) {
            Bukkit.getGlobalRegionScheduler().run(plugin, (ignored) -> task.run());
        }

        public static void runTaskLater(Plugin plugin, Runnable task, long delay) {
            Bukkit.getGlobalRegionScheduler().runDelayed(plugin, (ignored) -> task.run(), Math.max(1L, delay));
        }

        public static void runTaskTimer(Plugin plugin, Runnable task, long delay, long fixedRate) {
            Bukkit.getGlobalRegionScheduler().runAtFixedRate(plugin, (ignored) -> task.run(), Math.max(1L, delay), Math.max(1L, fixedRate));
        }

        public static void runTaskAsynchronously(Plugin plugin, Runnable task) {
            Bukkit.getAsyncScheduler().runNow(plugin, (ignored) -> task.run());
        }

        public static void runTaskLaterAsynchronously(Plugin plugin, Runnable task, long delay) {
            Bukkit.getAsyncScheduler().runDelayed(plugin, (ignored) -> task.run(), delay * 50L, TimeUnit.MILLISECONDS);
        }

        public static void runTaskTimerAsynchronously(Plugin plugin, Runnable task, long delay, long fixedRate) {
            Bukkit.getAsyncScheduler().runAtFixedRate(plugin, (ignored) -> task.run(), delay * 50L, fixedRate * 50L, TimeUnit.MILLISECONDS);
        }
    }

    public static class REGION {
        public static void runTask(Plugin plugin, Chunk chunk, Runnable task) {
            Bukkit.getRegionScheduler().run(plugin, chunk.getWorld(), chunk.getX(), chunk.getZ(), (ignored) -> task.run());
        }

        public static void runTask(Plugin plugin, Location location, Runnable task) {
            Bukkit.getRegionScheduler().run(plugin, location, (ignored) -> task.run());
        }

        public static void runTaskLater(Plugin plugin, Chunk chunk, Runnable task, long delay) {
            Bukkit.getRegionScheduler().runDelayed(plugin, chunk.getWorld(), chunk.getX(), chunk.getZ(), (ignored) -> task.run(), Math.max(1L, delay));
        }

        public static void runTaskLater(Plugin plugin, Location location, Runnable task, long delay) {
            Bukkit.getRegionScheduler().runDelayed(plugin, location, (ignored) -> task.run(), Math.max(1L, delay));
        }

        public static void runTaskTimer(Plugin plugin, Chunk chunk, Runnable task, long delay, long fixedRate) {
            Bukkit.getRegionScheduler().runAtFixedRate(plugin, chunk.getWorld(), chunk.getX(), chunk.getZ(), (ignored) -> task.run(), Math.max(1L, delay), Math.max(1L, fixedRate));
        }

        public static void runTaskTimer(Plugin plugin, Location location, Runnable task, long delay, long fixedRate) {
            Bukkit.getRegionScheduler().runAtFixedRate(plugin, location, (ignored) -> task.run(), Math.max(1L, delay), Math.max(1L, fixedRate));
        }
    }

    public static class ENTITY {
        public static void runTask(Plugin plugin, Entity entity, Runnable task) {
            entity.getScheduler().run(plugin, (ignored) -> task.run(), null);
        }

        public static void runTaskLater(Plugin plugin, Entity entity, Runnable task, long delay) {
            entity.getScheduler().runDelayed(plugin, (ignored) -> task.run(), null, Math.max(1L, delay));
        }

        public static void runTaskTimer(Plugin plugin, Entity entity, Runnable task, long delay, long fixedRate) {
            entity.getScheduler().runAtFixedRate(plugin, (ignored) -> task.run(), null, Math.max(1L, delay), Math.max(1L, fixedRate));
        }
    }

}