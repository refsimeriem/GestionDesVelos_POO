
package model;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class GestionFichiers {

    private static final String FICHIER = "systeme_velos.dat";

    // GET THE APPLICATION FOLDER
    private static File obtenirFichier() throws Exception {

        File emplacement = new File(
            GestionFichiers.class
                .getProtectionDomain()
                .getCodeSource()
                .getLocation()
                .toURI()
        );

        // If running from a JAR, use its parent folder.
        // If running from Eclipse, use the compiled classes folder.
        File dossier;

        if (emplacement.isFile()) {
            dossier = emplacement.getParentFile();
        } else {
            dossier = emplacement;
        }

        return new File(dossier, FICHIER);
    }

    // SAVE SYSTEM DATA
    public static void sauvegarder(SystemeVelos systeme) {

        try {

            File fichier = obtenirFichier();

            try (ObjectOutputStream sortie =
                    new ObjectOutputStream(
                        new FileOutputStream(fichier))) {

                sortie.writeObject(systeme);
            }

            System.out.println(
                "Donnees sauvegardees : " + fichier.getAbsolutePath()
            );

        } catch (Exception e) {

            System.out.println(
                "Erreur de sauvegarde : " + e.getMessage()
            );

            e.printStackTrace();
        }
    }

    // LOAD SYSTEM DATA
    public static SystemeVelos charger() {

        try {

            File fichier = obtenirFichier();

            if (!fichier.exists()) {

                System.out.println(
                    "Aucune sauvegarde trouvee. Nouveau systeme."
                );

                return new SystemeVelos();
            }

            try (ObjectInputStream entree =
                    new ObjectInputStream(
                        new FileInputStream(fichier))) {

                SystemeVelos systeme =
                    (SystemeVelos) entree.readObject();

                System.out.println(
                    "Donnees chargees : " + fichier.getAbsolutePath()
                );

                return systeme;
            }

        } catch (Exception e) {

            System.out.println(
                "Erreur de chargement : " + e.getMessage()
            );

            e.printStackTrace();

            return new SystemeVelos();
        }
    }
}
