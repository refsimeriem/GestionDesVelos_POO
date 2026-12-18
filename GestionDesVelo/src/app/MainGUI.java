
package app;

import javax.swing.SwingUtilities;

import model.SystemeVelos;
import model.GestionFichiers;
import ui.FenetrePrincipale;

public class MainGUI {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Load previous data
            SystemeVelos systeme = GestionFichiers.charger();

            // Open the main window
            new FenetrePrincipale(systeme);

        });
    }
}
