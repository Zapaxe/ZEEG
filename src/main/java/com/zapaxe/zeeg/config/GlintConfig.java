package com.zapaxe.zeeg.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.zapaxe.zeeg.GlintComponent;
import com.zapaxe.zeeg.ZEEG;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public class GlintConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("zeeg.json");
    private static int red = 150;
    private static int green = 75;
    private static int blue = 200;
    private static int strength = 255;
    private static boolean rainbow = false;
    private static int rainbowSpeed = 25;
    private static int cycleMode = 0;
    private static int red2 = 255;
    private static int green2 = 255;
    private static int blue2 = 255;
    private static final List<NamedColor> namedColors = new ArrayList<>();
    private static final List<ItemColor> itemColors = new ArrayList<>();

    private static boolean packOverridesEnabled = false;
    private static final List<PackData> packsData = new ArrayList<>();
    private static final Set<String> enabledPackIds = new HashSet<>();

    public static int getRed() {
        for (int i = packsData.size() - 1; i >= 0; i--) {
            if (packOverridesEnabled && enabledPackIds.contains(packsData.get(i).packId))
                return packsData.get(i).red;
        }
        return red;
    }
    public static int getGreen() {
        for (int i = packsData.size() - 1; i >= 0; i--) {
            if (packOverridesEnabled && enabledPackIds.contains(packsData.get(i).packId))
                return packsData.get(i).green;
        }
        return green;
    }
    public static int getBlue() {
        for (int i = packsData.size() - 1; i >= 0; i--) {
            if (packOverridesEnabled && enabledPackIds.contains(packsData.get(i).packId))
                return packsData.get(i).blue;
        }
        return blue;
    }

    public static int getStrength() {
        for (int i = packsData.size() - 1; i >= 0; i--) {
            if (packOverridesEnabled && enabledPackIds.contains(packsData.get(i).packId))
                return packsData.get(i).strength;
        }
        return strength;
    }

    public static boolean getRainbow() {
        for (int i = packsData.size() - 1; i >= 0; i--) {
            if (packOverridesEnabled && enabledPackIds.contains(packsData.get(i).packId))
                return packsData.get(i).rainbow;
        }
        return rainbow;
    }

    public static int getRainbowSpeed() {
        for (int i = packsData.size() - 1; i >= 0; i--) {
            if (packOverridesEnabled && enabledPackIds.contains(packsData.get(i).packId))
                return packsData.get(i).rainbowSpeed;
        }
        return rainbowSpeed;
    }

    public static int getCycleMode() {
        for (int i = packsData.size() - 1; i >= 0; i--) {
            if (packOverridesEnabled && enabledPackIds.contains(packsData.get(i).packId))
                return packsData.get(i).cycleMode;
        }
        return cycleMode;
    }

    public static int getRed2() {
        for (int i = packsData.size() - 1; i >= 0; i--) {
            if (packOverridesEnabled && enabledPackIds.contains(packsData.get(i).packId))
                return packsData.get(i).red2;
        }
        return red2;
    }

    public static int getGreen2() {
        for (int i = packsData.size() - 1; i >= 0; i--) {
            if (packOverridesEnabled && enabledPackIds.contains(packsData.get(i).packId))
                return packsData.get(i).green2;
        }
        return green2;
    }

    public static int getBlue2() {
        for (int i = packsData.size() - 1; i >= 0; i--) {
            if (packOverridesEnabled && enabledPackIds.contains(packsData.get(i).packId))
                return packsData.get(i).blue2;
        }
        return blue2;
    }

    public static int getFileRed() { return red; }
    public static int getFileGreen() { return green; }
    public static int getFileBlue() { return blue; }
    public static int getFileStrength() { return strength; }
    public static boolean getFileRainbow() { return rainbow; }
    public static int getFileRainbowSpeed() { return rainbowSpeed; }
    public static int getFileCycleMode() { return cycleMode; }
    public static int getFileRed2() { return red2; }
    public static int getFileGreen2() { return green2; }
    public static int getFileBlue2() { return blue2; }

    public static void setRed(int r) { red = clamp(r); }
    public static void setGreen(int g) { green = clamp(g); }
    public static void setBlue(int b) { blue = clamp(b); }
    public static void setStrength(int s) { strength = clamp(s); }
    public static void setRainbow(boolean r) { rainbow = r; }
    public static void setRainbowSpeed(int s) { rainbowSpeed = clampSpeed(s); }
    public static void setCycleMode(int m) { cycleMode = m; }
    public static void setRed2(int r) { red2 = clamp(r); }
    public static void setGreen2(int g) { green2 = clamp(g); }
    public static void setBlue2(int b) { blue2 = clamp(b); }

    public static List<NamedColor> getNamedColors() {
        return namedColors;
    }
    public static List<ItemColor> getItemColors() {
        return itemColors;
    }

    public static boolean isPackOverridesEnabled() { return packOverridesEnabled; }
    public static void setPackOverridesEnabled(boolean v) { packOverridesEnabled = v; }

    public static boolean isPackEnabled(String packId) { return enabledPackIds.contains(packId); }
    public static void setPackEnabled(String packId, boolean en) {
        if (en) enabledPackIds.add(packId); else enabledPackIds.remove(packId);
    }

    public static List<PackData> getPacksData() { return packsData; }

    public static void setResourcePackConfigs(List<PackData> packs) {
        packsData.clear();
        packsData.addAll(packs);
        Set<String> current = new HashSet<>();
        for (PackData pd : packs) {
            current.add(pd.packId);
            enabledPackIds.add(pd.packId);
        }
        enabledPackIds.retainAll(current);
    }

    public static void clearResourcePackData() {
        packsData.clear();
    }

    static PackData readPackConfig(String packId, java.io.Reader reader) {
        Data data = GSON.fromJson(reader, Data.class);
        PackData pd = new PackData();
        pd.packId = packId;
        if (data != null) {
            pd.red = clamp(data.red);
            pd.green = clamp(data.green);
            pd.blue = clamp(data.blue);
            pd.strength = clamp(data.strength);
            pd.rainbow = data.rainbow;
            pd.rainbowSpeed = clampSpeed(data.rainbowSpeed);
            pd.cycleMode = data.cycleMode;
            if (pd.cycleMode == 0 && pd.rainbow) {
                pd.cycleMode = 1;
            }
            pd.red2 = clamp(data.red2);
            pd.green2 = clamp(data.green2);
            pd.blue2 = clamp(data.blue2);
            if (data.namedColors != null) pd.namedColors.addAll(data.namedColors);
            if (data.itemColors != null) pd.itemColors.addAll(data.itemColors);
        }
        return pd;
    }

    public static class PackData {
        String packId;
        int red = 150, green = 75, blue = 200, strength = 255;
        boolean rainbow = false;
        int rainbowSpeed = 25;
        int cycleMode = 0;
        int red2 = 255, green2 = 255, blue2 = 255;
        final List<NamedColor> namedColors = new ArrayList<>();
        final List<ItemColor> itemColors = new ArrayList<>();
        PackData() {}
        public String getPackId() { return packId; }
        public int getRed() { return red; }
        public int getGreen() { return green; }
        public int getBlue() { return blue; }
        public int getStrength() { return strength; }
        public boolean isRainbow() { return rainbow; }
        public int getRainbowSpeed() { return rainbowSpeed; }
        public int getCycleMode() { return cycleMode; }
        public int getRed2() { return red2; }
        public int getGreen2() { return green2; }
        public int getBlue2() { return blue2; }
        public List<NamedColor> getNamedColors() { return namedColors; }
        public List<ItemColor> getItemColors() { return itemColors; }
    }

    private static int clamp(int v) { return Math.max(0, Math.min(255, v)); }
    private static int clampSpeed(int v) { return Math.max(1, Math.min(100, v)); }

    public static String getShaderVec4() {
        float r = getRed() / 255.0f;
        float g = getGreen() / 255.0f;
        float b = getBlue() / 255.0f;
        float s = getStrength() / 255.0f;
        return String.format("%.2f, %.2f, %.2f, %.2f", r, g, b, s);
    }

    public static NamedColor matchName(String customName) {
        if (customName == null || customName.isEmpty()) return null;
        if (packOverridesEnabled) {
            for (int i = packsData.size() - 1; i >= 0; i--) {
                if (enabledPackIds.contains(packsData.get(i).packId)) {
                    for (NamedColor nc : packsData.get(i).namedColors) {
                        if (nc.name.equals(customName)) return nc;
                    }
                }
            }
        }
        for (NamedColor nc : namedColors) {
            if (nc.name.equals(customName)) return nc;
        }
        return null;
    }

    /**
     * Resolves the explicit glint color configured for an item stack through a
     * data component, a named color, or an item-color entry. Returns {@code null}
     * when the stack has no explicit override and the global color should be used.
     * Array layout: red, green, blue, strength, rainbow (0/1), speed, cycleMode, red2, green2, blue2.
     */
    public static int[] resolveItemColor(ItemStack stack) {
        int r = -1, g = -1, b = -1, s = 255, spd = 25, mode = 0, r2 = 255, g2 = 255, b2 = 255;
        boolean rainbow = false;
        if (stack != null && !stack.isEmpty()) {
            GlintComponent comp = stack.get(GlintComponent.TYPE);
            if (comp != null) {
                r = comp.r(); g = comp.g(); b = comp.b(); s = comp.strength();
                mode = comp.cycleMode(); spd = comp.speed();
                r2 = comp.r2(); g2 = comp.g2(); b2 = comp.b2();
                rainbow = (mode == 1);
            }
            Component customName = stack.get(DataComponents.CUSTOM_NAME);
            if (customName != null) {
                String name = customName.getString();
                NamedColor match = matchName(name);
                if (match != null) {
                    r = match.getRed(); g = match.getGreen(); b = match.getBlue(); s = match.getStrength();
                    rainbow = match.isRainbow(); spd = match.getRainbowSpeed(); mode = match.getCycleMode();
                    r2 = match.getRed2(); g2 = match.getGreen2(); b2 = match.getBlue2();
                }
            }
            if (r == -1) {
                String itemId = BuiltInRegistries.ITEM.getKey(stack.getItem()).toString();
                ItemColor itemMatch = matchItem(itemId);
                if (itemMatch != null) {
                    r = itemMatch.getRed(); g = itemMatch.getGreen(); b = itemMatch.getBlue(); s = itemMatch.getStrength();
                    rainbow = itemMatch.isRainbow(); spd = itemMatch.getRainbowSpeed(); mode = itemMatch.getCycleMode();
                    r2 = itemMatch.getRed2(); g2 = itemMatch.getGreen2(); b2 = itemMatch.getBlue2();
                }
            }
        }
        if (r == -1) {
            return null;
        }
        return new int[]{r, g, b, s, rainbow ? 1 : 0, spd, mode, r2, g2, b2};
    }

    private static final Set<String> warnedItems = new HashSet<>();

    public static ItemColor matchItem(String itemId) {
        if (itemId == null || itemId.isEmpty()) return null;
        if (packOverridesEnabled) {
            for (int i = packsData.size() - 1; i >= 0; i--) {
                if (enabledPackIds.contains(packsData.get(i).packId)) {
                    for (ItemColor ic : packsData.get(i).itemColors) {
                        if (ic.itemId.equals(itemId)) return ic;
                    }
                }
            }
        }
        for (ItemColor ic : itemColors) {
            if (ic.itemId.equals(itemId)) return ic;
        }
        if (!itemId.startsWith("minecraft:") && warnedItems.add(itemId)) {
            StringBuilder sb = new StringBuilder();
            for (ItemColor ic : itemColors) {
                if (sb.length() > 0) sb.append(", ");
                sb.append("'").append(ic.itemId).append("'");
            }
            ZEEG.LOGGER.warn("No item match for '{}'. Configured items: [{}]", itemId, sb);
        }
        return null;
    }

    public static void load() {
        try {
            if (Files.exists(PATH)) {
                try (java.io.Reader reader = Files.newBufferedReader(PATH)) {
                    Data data = GSON.fromJson(reader, Data.class);
                    if (data != null) {
                        packOverridesEnabled = data.packOverridesEnabled;
                        enabledPackIds.clear();
                        if (data.enabledPacks != null) enabledPackIds.addAll(data.enabledPacks);
                        red = clamp(data.red);
                        green = clamp(data.green);
                        blue = clamp(data.blue);
                        strength = clamp(data.strength);
                        rainbow = data.rainbow;
                        rainbowSpeed = clampSpeed(data.rainbowSpeed);
                        cycleMode = data.cycleMode;
                        if (cycleMode == 0 && rainbow) {
                            cycleMode = 1;
                        }
                        red2 = clamp(data.red2);
                        green2 = clamp(data.green2);
                        blue2 = clamp(data.blue2);
                        namedColors.clear();
                        if (data.namedColors != null) namedColors.addAll(data.namedColors);
                        itemColors.clear();
                        if (data.itemColors != null) itemColors.addAll(data.itemColors);
                    }
                }
            }
        } catch (IOException e) {
            ZEEG.LOGGER.error("Failed to load config", e);
        }
    }

    public static void save() {
        try {
            Files.createDirectories(PATH.getParent());
            try (java.io.Writer writer = Files.newBufferedWriter(PATH)) {
                rainbow = (cycleMode == 1);
                GSON.toJson(new Data(red, green, blue, strength, rainbow, rainbowSpeed, cycleMode, red2, green2, blue2, packOverridesEnabled, new ArrayList<>(enabledPackIds), namedColors, itemColors), writer);
            }
        } catch (IOException e) {
            ZEEG.LOGGER.error("Failed to save config", e);
        }
    }

    public static class NamedColor {
        String name;
        int red, green, blue;
        int strength = 255;
        boolean rainbow = false;
        int rainbowSpeed = 25;
        int cycleMode = 0;
        int red2 = 255, green2 = 255, blue2 = 255;
        NamedColor() {}
        public NamedColor(String name, int r, int g, int b) {
            this.name = name; red = r; green = g; blue = b;
        }
        public NamedColor(String name, int r, int g, int b, int s) {
            this.name = name; red = r; green = g; blue = b; strength = clamp(s);
        }
        public NamedColor(String name, int r, int g, int b, int s, boolean rainbow) {
            this.name = name; red = r; green = g; blue = b; strength = clamp(s); this.rainbow = rainbow;
        }
        public NamedColor(String name, int r, int g, int b, int s, boolean rainbow, int speed) {
            this.name = name; red = r; green = g; blue = b; strength = clamp(s); this.rainbow = rainbow; this.rainbowSpeed = clampSpeed(speed);
        }
        public NamedColor(String name, int r, int g, int b, int s, boolean rainbow, int speed, int cycleMode, int r2, int g2, int b2) {
            this.name = name; red = r; green = g; blue = b; strength = clamp(s); this.rainbow = rainbow; this.rainbowSpeed = clampSpeed(speed);
            this.cycleMode = cycleMode; this.red2 = clamp(r2); this.green2 = clamp(g2); this.blue2 = clamp(b2);
            if (this.cycleMode == 0 && this.rainbow) this.cycleMode = 1;
        }
        public String getName() { return name; }
        public void setName(String n) { name = n; }
        public int getRed() { return red; }
        public int getGreen() { return green; }
        public int getBlue() { return blue; }
        public int getStrength() { return strength; }
        public boolean isRainbow() { return rainbow; }
        public int getRainbowSpeed() { return rainbowSpeed; }
        public int getCycleMode() { return cycleMode; }
        public int getRed2() { return red2; }
        public int getGreen2() { return green2; }
        public int getBlue2() { return blue2; }
        public void setRed(int r) { red = clamp(r); }
        public void setGreen(int g) { green = clamp(g); }
        public void setBlue(int b) { blue = clamp(b); }
        public void setStrength(int s) { strength = clamp(s); }
        public void setRainbow(boolean r) { rainbow = r; }
        public void setRainbowSpeed(int s) { rainbowSpeed = clampSpeed(s); }
        public void setCycleMode(int m) { cycleMode = m; }
        public void setRed2(int r) { red2 = clamp(r); }
        public void setGreen2(int g) { green2 = clamp(g); }
        public void setBlue2(int b) { blue2 = clamp(b); }
    }

    public static class ItemColor {
        String itemId;
        int red, green, blue;
        int strength = 255;
        boolean rainbow = false;
        int rainbowSpeed = 25;
        int cycleMode = 0;
        int red2 = 255, green2 = 255, blue2 = 255;
        ItemColor() {}
        public ItemColor(String itemId, int r, int g, int b) {
            this.itemId = itemId; red = r; green = g; blue = b;
        }
        public ItemColor(String itemId, int r, int g, int b, int s) {
            this.itemId = itemId; red = r; green = g; blue = b; strength = clamp(s);
        }
        public ItemColor(String itemId, int r, int g, int b, int s, boolean rainbow) {
            this.itemId = itemId; red = r; green = g; blue = b; strength = clamp(s); this.rainbow = rainbow;
        }
        public ItemColor(String itemId, int r, int g, int b, int s, boolean rainbow, int speed) {
            this.itemId = itemId; red = r; green = g; blue = b; strength = clamp(s); this.rainbow = rainbow; this.rainbowSpeed = clampSpeed(speed);
        }
        public ItemColor(String itemId, int r, int g, int b, int s, boolean rainbow, int speed, int cycleMode, int r2, int g2, int b2) {
            this.itemId = itemId; red = r; green = g; blue = b; strength = clamp(s); this.rainbow = rainbow; this.rainbowSpeed = clampSpeed(speed);
            this.cycleMode = cycleMode; this.red2 = clamp(r2); this.green2 = clamp(g2); this.blue2 = clamp(b2);
            if (this.cycleMode == 0 && this.rainbow) this.cycleMode = 1;
        }
        public String getItemId() { return itemId; }
        public void setItemId(String id) { itemId = id; }
        public int getRed() { return red; }
        public int getGreen() { return green; }
        public int getBlue() { return blue; }
        public int getStrength() { return strength; }
        public boolean isRainbow() { return rainbow; }
        public int getRainbowSpeed() { return rainbowSpeed; }
        public int getCycleMode() { return cycleMode; }
        public int getRed2() { return red2; }
        public int getGreen2() { return green2; }
        public int getBlue2() { return blue2; }
        public void setRed(int r) { red = clamp(r); }
        public void setGreen(int g) { green = clamp(g); }
        public void setBlue(int b) { blue = clamp(b); }
        public void setStrength(int s) { strength = clamp(s); }
        public void setRainbow(boolean r) { rainbow = r; }
        public void setRainbowSpeed(int s) { rainbowSpeed = clampSpeed(s); }
        public void setCycleMode(int m) { cycleMode = m; }
        public void setRed2(int r) { red2 = clamp(r); }
        public void setGreen2(int g) { green2 = clamp(g); }
        public void setBlue2(int b) { blue2 = clamp(b); }
    }

    private static class Data {
        int red, green, blue;
        int strength = 255;
        boolean rainbow = false;
        int rainbowSpeed = 25;
        int cycleMode = 0;
        int red2 = 255, green2 = 255, blue2 = 255;
        boolean packOverridesEnabled;
        List<String> enabledPacks;
        List<NamedColor> namedColors;
        List<ItemColor> itemColors;
        Data() {}
        Data(int r, int g, int b, int s, boolean rainbow, int rainbowSpeed, int cycleMode, int r2, int g2, int b2, boolean poe, List<String> ep, List<NamedColor> nc, List<ItemColor> ic) {
            red = r; green = g; blue = b; strength = s; this.rainbow = rainbow; this.rainbowSpeed = rainbowSpeed;
            this.cycleMode = cycleMode; this.red2 = r2; this.green2 = g2; this.blue2 = b2;
            packOverridesEnabled = poe; enabledPacks = ep; namedColors = nc; itemColors = ic;
        }
    }
}
