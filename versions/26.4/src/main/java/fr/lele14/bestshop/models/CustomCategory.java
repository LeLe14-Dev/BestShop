package fr.lele14.bestshop.models;

import org.bukkit.Material;

import java.util.ArrayList;
import java.util.List;

public class CustomCategory {

    private final String name;
    private final String configID;

    private Material icon;
    private final String iName;

    private final int position;

    private final String permissionName;
    private final boolean permission;

    private final List<CustomItem> items = new ArrayList<>();

    public CustomCategory(String name, String configID, boolean permission, String mName, int position) {

        this.name = name;
        this.configID = configID;
        this.position = position;

        Material material = Material.matchMaterial(mName);
        this.iName = mName;

        if (!(material == null)) {

            this.icon = material;
        }

        this.permissionName = "bestshop.open." + configID.toLowerCase();
        this.permission = permission;
    }

    public String getName() {

        return name;
    }

    public String getConfigID() {

        return configID;
    }

    public Material getIcon() {

        return icon;
    }

    public String getIconName() {

        return iName;
    }

    public int getPosition() {

        return position;
    }

    public List<CustomItem> getItems() {

        return items;
    }

    public CustomCategory getObject() {

        return this;
    }

    public String getPermissionName() {

        return permissionName;
    }

    public boolean getPermissionStatus() {

        return permission;
    }

    public void addItem(CustomItem item) {

        items.add(item);
    }
}
