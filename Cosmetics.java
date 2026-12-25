package com.example.topi;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import net.fabricmc.loader.api.FabricLoader;

/** Daftar kosmetik. Tambah kosmetik baru cukup di file ini. */
public final class Cosmetics {
    public record Box(String color, float x, float y, float z, int w, int h, int d) {}
    public record Item(String name, List<Box> boxes) {}

    private static Box b(String c, float x, float y, float z, int w, int h, int d) {
        return new Box(c, x, y, z, w, h, d);
    }

    // Koordinat relatif ke kepala: y negatif = ke atas, z negatif = depan
    public static final List<Item> HATS = List.of(
        new Item("Tidak ada", List.of()),
        new Item("Topi Tinggi", List.of(
            b("dark", -5, -9, -5, 10, 1, 10), b("dark", -3, -16, -3, 6, 7, 6),
            b("red", -3.25F, -11, -3.25F, 7, 2, 7))),
        new Item("Kelinci", List.of(
            b("white", -5, -10, -5, 10, 3, 10),
            b("white", -4, -17, -1, 2, 7, 2), b("white", 2, -17, -1, 2, 7, 2),
            b("pink", -3.5F, -16, -1.2F, 1, 5, 1), b("pink", 2.5F, -16, -1.2F, 1, 5, 1),
            b("dark", -3, -9, -5.2F, 1, 1, 1), b("dark", 2, -9, -5.2F, 1, 1, 1))),
        new Item("Katak", List.of(
            b("green", -5, -10, -5, 10, 3, 10),
            b("green", -4, -13, -4, 3, 3, 3), b("green", 1, -13, -4, 3, 3, 3),
            b("dark", -3, -12, -4.2F, 1, 1, 1), b("dark", 2, -12, -4.2F, 1, 1, 1))),
        new Item("Mahkota", List.of(
            b("yellow", -4.5F, -10, -4.5F, 9, 2, 9),
            b("yellow", -4.5F, -13, -4.5F, 2, 3, 2), b("yellow", 2.5F, -13, -4.5F, 2, 3, 2),
            b("yellow", -4.5F, -13, 2.5F, 2, 3, 2), b("yellow", 2.5F, -13, 2.5F, 2, 3, 2),
            b("red", -1, -10, -5, 2, 2, 1))));

    // Sayap kanan saja (x positif); sayap kiri otomatis dicerminkan
    public static final List<Item> WINGS = List.of(
        new Item("Tidak ada", List.of()),
        new Item("Malaikat", List.of(
            b("white", 0, -4, 0, 5, 3, 1), b("white", 3, -6, 0, 7, 3, 1),
            b("white", 1, -1, 0, 8, 3, 1), b("white", 2, 2, 0, 5, 3, 1),
            b("white", 3, 5, 0, 2, 3, 1))),
        new Item("Peri", List.of(
            b("pink", 1, -6, 0, 8, 7, 1), b("white", 3, -4, -0.2F, 4, 3, 1),
            b("pink", 1, 2, 0, 5, 5, 1))),
        new Item("Naga", List.of(
            b("dark", 0, -4, 0, 12, 2, 1), b("red", 2, -2, 0, 10, 5, 1),
            b("red", 4, 3, 0, 3, 3, 1), b("red", 9, 3, 0, 3, 4, 1))));

    public static int hat = 1;
    public static int wing = 1;

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("topi.txt");
    }

    public static void load() {
        try {
            String[] s = Files.readString(file()).trim().split(",");
            hat = Math.floorMod(Integer.parseInt(s[0]), HATS.size());
            wing = Math.floorMod(Integer.parseInt(s[1]), WINGS.size());
        } catch (IOException | RuntimeException ignored) {
            // belum ada file simpanan, pakai bawaan
        }
    }

    public static void save() {
        try {
            Files.writeString(file(), hat + "," + wing);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
