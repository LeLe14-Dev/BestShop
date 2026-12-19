package fr.lele14.bestshop.manager;

import fr.lele14.bestshop.BestShop;
import fr.lele14.bestshop.models.CustomCategory;
import fr.lele14.bestshop.models.CustomItem;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;

import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;

import java.util.ArrayList;
import java.util.List;

public class Manager {

    private static final List<CustomCategory> categories = new ArrayList<>();

    public static void init() {

        categories.clear();

        ConfigurationSection categorySection = BestShop.getPlugin().getConfig().getConfigurationSection("categories");

        if (!(categorySection == null)) {

            for (String category : categorySection.getKeys(false)) {

                String name = BestShop.getPlugin().getConfig().getString("categories." + category + ".name");
                String mName = BestShop.getPlugin().getConfig().getString("categories." + category + ".icon");

                int position = BestShop.getPlugin().getConfig().getInt("categories." + category + ".position");

                boolean permission = BestShop.getPlugin().getConfig().getBoolean("categories." + category + ".permission");

                CustomCategory c = new CustomCategory(name, category, permission,  mName, position);
                categories.add(c);

                if (permission && Bukkit.getPluginManager().getPermission(c.getPermissionName()) == null) {

                    Bukkit.getPluginManager().addPermission(
                            new Permission(
                                    c.getPermissionName(),
                                    "This permission allows you to open the category " + category + ".",
                                    PermissionDefault.OP
                            )
                    );
                }

                if (!permission) {

                    Bukkit.getPluginManager().removePermission(c.getPermissionName());
                }
            }
        }

        ConfigurationSection itemSection = BestShop.getPlugin().getConfig().getConfigurationSection("items");

        if (!(itemSection == null)) {

            for (String lastCategory : itemSection.getKeys(false)) {

                int category = Integer.parseInt(lastCategory);

                String materialName = BestShop.getPlugin().getConfig().getString("items." + category + ".material");
                Material material = Material.valueOf(materialName);

                String categoryID = BestShop.getPlugin().getConfig().getString("items." + category + ".category");
                CustomCategory categoryObject = null;

                for (CustomCategory potentialCategory : categories) {

                    String potentialCategoryID = potentialCategory.getConfigID();

                    if (potentialCategoryID.equalsIgnoreCase(categoryID)) {

                        categoryObject = potentialCategory;
                    }
                }

                int price = BestShop.getPlugin().getConfig().getInt("items." + category + ".purchase-price");
                int sell_price = BestShop.getPlugin().getConfig().getInt("items." + category + ".selling-price");

                if (!(categoryObject == null)) {

                    CustomItem item = new CustomItem(material, categoryObject, price, sell_price);
                    categoryObject.addItem(item);
                }
            }
        }
    }

    public static List<CustomCategory> getCategories() {

        return categories;
    }
}