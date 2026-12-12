package fr.lele14.bestshop.menus;

import fr.lele14.bestshop.models.CustomCategory;
import fr.lele14.bestshop.BestShop;
import fr.lele14.bestshop.manager.Manager;
import fr.lele14.bestshop.utils.MMAPI;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import net.kyori.adventure.text.Component;

import java.util.Arrays;
import java.util.List;

public class MainInventory implements Listener {

    private static Component menuTitle;

    public static void openInventory(Player p) {

        String inventoryName = BestShop.getPlugin().getConfig().getString("menu-name");
        List<CustomCategory> categories = Manager.getCategories();
        menuTitle = MMAPI.makeCompatible(inventoryName);

        Inventory inv = Bukkit.createInventory(null, 3*9, MMAPI.makeCompatible(inventoryName));

        for (CustomCategory category : categories) {

            String name = category.getName();
            Material icon = category.getIcon();
            int position = category.getPosition();

            if (icon == null) {

                icon = Material.PAPER;
            }

            ItemStack item = new ItemStack(icon);
            ItemMeta meta = item.getItemMeta();

            meta.displayName(MMAPI.makeCompatible(name));
            meta.lore(MMAPI.makeListCompatible(Arrays.asList("", "<#959fab><b><italic:false>Click Gauche :</b> Accéder à la</reset>", "<#959fab><italic:false>catégorie</reset>")));

            item.setItemMeta(meta);

            inv.setItem(position - 1, item);
        }

        p.openInventory(inv);

    }

    @EventHandler
    public void onClick(InventoryClickEvent e) {

        Player p = (Player) e.getWhoClicked();
        int slot = e.getRawSlot();

        if (!e.getView().title().equals(menuTitle)) return;

        Inventory inv = e.getClickedInventory();
        if (inv == null) return;

        e.setCancelled(true);

        for (CustomCategory category : Manager.getCategories()) {

            int position = category.getPosition();

            if (slot == position - 1) {

                if (slot < 0 || slot >= e.getInventory().getSize()) {

                    p.sendMessage(MMAPI.makeCompatible("<#f22222>✘ Une erreur inconnue est survenue !</reset>"));
                    BestShop.getPlugin().getLogger().severe("Position invalide (" + position + ") pour la catégorie " + category.getConfigID());
                    return;
                }

                if (category.getPermissionStatus() && !p.hasPermission(category.getPermissionName())) {

                    p.sendMessage(MMAPI.makeCompatible("<#f22222>✘ Vous n'avez pas la permission d'accéder à cette catégorie !</reset>"));
                    return;
                }

                CategoryInventory.openInventory(p, category);
            }
        }
    }
}