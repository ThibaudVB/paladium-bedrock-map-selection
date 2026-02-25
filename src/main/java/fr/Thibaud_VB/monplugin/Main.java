package fr.Thibaud_VB.monplugin;

import cn.nukkit.Player;
import cn.nukkit.event.EventHandler;
import cn.nukkit.event.Listener;
import cn.nukkit.event.player.PlayerFormRespondedEvent;
import cn.nukkit.event.player.PlayerInteractEvent;
import cn.nukkit.event.player.PlayerJoinEvent;
import cn.nukkit.form.element.ElementButton;
import cn.nukkit.form.response.FormResponseSimple;
import cn.nukkit.form.window.FormWindowSimple;
import cn.nukkit.item.Item;
import cn.nukkit.level.Position;
import cn.nukkit.plugin.PluginBase;
import cn.nukkit.utils.TextFormat;

public class Main extends PluginBase implements Listener {

    @Override
    public void onEnable() {
        this.getLogger().info(TextFormat.GREEN + "Plugin activé !");
        this.getServer().getPluginManager().registerEvents(this, this);
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player joueur = event.getPlayer();

        // On donne la montre à la connexion
        joueur.getInventory().clearAll();
        Item montre = Item.get(Item.CLOCK, 0, 1);
        montre.setCustomName(TextFormat.GOLD + "Menu Serveur");
        joueur.getInventory().addItem(montre);
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        Player joueur = event.getPlayer();
        Item item = event.getItem();

        // Si clic droit avec une montre
        if (item.getId() == Item.CLOCK && (event.getAction() == PlayerInteractEvent.Action.RIGHT_CLICK_AIR || event.getAction() == PlayerInteractEvent.Action.RIGHT_CLICK_BLOCK)) {

            // ATTENTION : Le titre DOIT être "Menu Serveur" pour que ton Resource Pack le détecte !
            FormWindowSimple menu = new FormWindowSimple("Menu Serveur", "");

            // On ajoute les boutons avec le texte EXACT de ton server_form.json
            menu.addButton(new ElementButton("FaRMLAND"));
            menu.addButton(new ElementButton("MINAGE"));
            menu.addButton(new ElementButton("DUNGEON"));
            menu.addButton(new ElementButton("WARZONE"));
            menu.addButton(new ElementButton("KILMORDRA"));
            menu.addButton(new ElementButton("XANOTH"));
            menu.addButton(new ElementButton("EGOPOLIS"));
            menu.addButton(new ElementButton("RELORIA"));
            menu.addButton(new ElementButton("RUNEGARD"));

            joueur.showFormWindow(menu, 1001);
        }
    }

    @EventHandler
    public void onFormResponse(PlayerFormRespondedEvent event) {
        Player joueur = event.getPlayer();

        if (event.getFormID() == 1001) {
            if (event.getResponse() == null) return;

            FormResponseSimple reponse = (FormResponseSimple) event.getResponse();
            int boutonClique = reponse.getClickedButtonId();

            // On récupère le monde actuel du joueur
            cn.nukkit.level.Level monde = joueur.getLevel();

            // Tes coordonnées et couleurs exactes !
            switch (boutonClique) {
                case 0: // FaRMLAND
                    joueur.sendMessage(TextFormat.GREEN + "Téléportation vers FaRMLAND...");
                    joueur.teleport(new Position(-86, 70, -103, monde));
                    break;
                case 1: // MINAGE
                    joueur.sendMessage(TextFormat.GRAY + "Téléportation vers MINAGE...");
                    joueur.teleport(new Position(-74, 70, -111, monde));
                    break;
                case 2: // DUNGEON
                    joueur.sendMessage(TextFormat.DARK_RED + "Téléportation vers DUNGEON...");
                    joueur.teleport(new Position(-88, 70, -109, monde));
                    break;
                case 3: // WARZONE
                    joueur.sendMessage(TextFormat.RED + "Téléportation vers WARZONE...");
                    joueur.teleport(new Position(-91, 70, -97, monde));
                    break;
                case 4: // KILMORDRA
                    joueur.sendMessage(TextFormat.DARK_PURPLE + "Téléportation vers KILMORDRA...");
                    joueur.teleport(new Position(-76, 72, -80, monde));
                    break;
                case 5: // XANOTH
                    joueur.sendMessage(TextFormat.AQUA + "Téléportation vers XANOTH...");
                    joueur.teleport(new Position(-74, 72, -96, monde));
                    break;
                case 6: // EGOPOLIS
                    joueur.sendMessage(TextFormat.YELLOW + "Téléportation vers EGOPOLIS...");
                    joueur.teleport(new Position(-97, 71, -111, monde));
                    break;
                case 7: // RELORIA
                    joueur.sendMessage(TextFormat.LIGHT_PURPLE + "Téléportation vers RELORIA...");
                    joueur.teleport(new Position(-96, 70, -103, monde));
                    break;
                case 8: // RUNEGARD
                    joueur.sendMessage(TextFormat.GOLD + "Téléportation vers RUNEGARD...");
                    joueur.teleport(new Position(-81, 72, -89, monde));
                    break;
            }
        }
    }
}