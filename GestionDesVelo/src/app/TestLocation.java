
package app;

import model.*;
import exceptions.*;

public class TestLocation {

    public static void main(String[] args)
            throws Exception {

        // 1. Create the system
        SystemeVelos systeme = new SystemeVelos();

        // 2. Create a subscriber
        Abonne a1 = new Abonne(
            "A001",
            "Sarah",
            22,
            "Mensuel",
            2000.0
        );

        // 3. Create a bicycle
        Velo v1 = new VeloClassique(
            "V001",
            "Decathlon",
            100,
            "Standard"
        );

        // 4. Add them to the system
        systeme.ajouterUtilisateur(a1);
        systeme.ajouterVelo(v1);

        System.out.println("\n=== AVANT LOCATION ===");

        System.out.println("Solde : " + a1.getSolde());
        System.out.println("Disponible : " + v1.getDisponible());

        // 5. Rent the bicycle for 3 hours
        System.out.println("\n=== LOCATION ===");

        systeme.louerVelo("A001", "V001", 3);

        // 6. Check after renting
        System.out.println("\n=== APRES LOCATION ===");

        System.out.println("Solde : " + a1.getSolde());
        System.out.println("Disponible : " + v1.getDisponible());
        System.out.println("Abonne : " + v1.getIdAbonne());

        // 7. Return the bicycle
        System.out.println("\n=== RETOUR ===");

        systeme.retournerVelo("V001");

        // 8. Check after returning
        System.out.println("\n=== APRES RETOUR ===");

        System.out.println("Disponible : " + v1.getDisponible());
        System.out.println("Abonne : " + v1.getIdAbonne());
    }
}
