package app;
import model.*;
import exceptions.UtilisateurDejaExistantException;
import exceptions.AgeInvalideException;
import exceptions.VeloDejaExistantException;
import exceptions.VeloIntrouvableException;
import exceptions.SoldeInsuffisantException;
import exceptions.VeloIndisponibleException;
import exceptions.VeloIntrouvableException;

public class TestSystemeVelos {

	public static void main(String[] args) throws UtilisateurDejaExistantException,AgeInvalideException, VeloDejaExistantException{

        // Create the system
        SystemeVelos systeme = new SystemeVelos();

        // Create users
        Utilisateur u1 = new Utilisateur(
            "U001", "Hasna", 21
        );

        Abonne a1 = new Abonne(
            "A001", "Sarah", 22, "Mensuel", 2000.00
        );

        // Add users
        systeme.ajouterUtilisateur(u1);
        systeme.ajouterUtilisateur(a1);

        // Search user
        System.out.println("\n---RECHERCHE ---");

        Utilisateur resultat =
            systeme.rechercherUtilisateur("A001");

        if (resultat != null) {
            System.out.println(resultat);
        }

        // Try adding a duplicate user
        System.out.println("\n--- DOUBLON ---");

        try {
            systeme.ajouterUtilisateur(u1);

        } catch (UtilisateurDejaExistantException e) {

            System.out.println(e.getMessage());
        }

        // Delete user
        System.out.println("\n--- SUPPRESSION ---");

        systeme.supprimerUtilisateur("U001");
    {

    	System.out.println("\n=== GESTION DES VELOS ===");

    	// Create bicycles
    	Velo v1 = new VeloClassique(
    			"V001", "Alger Centre", 2024, "Standard"
    			);

    	Velo v2 = new VeloElectrique(
    			"V002", "Bab Ezzouar", 2025, 250
    			);

    	// Add bicycles
    	systeme.ajouterVelo(v1);
    	systeme.ajouterVelo(v2);

    	// Search bicycle
    	Velo resultatVelo = systeme.rechercherVelo("V001");

    	if (resultatVelo != null) {
    		System.out.println(resultatVelo);
    	}

    	// Test duplicate
    	try {
    		systeme.ajouterVelo(v1);

    	} catch (VeloDejaExistantException e) {
    	System.out.println(e.getMessage());
    	}

    	// Delete bicycle
    	try {
    		systeme.supprimerVelo("V001");

    	} catch (VeloIntrouvableException e) {
    		System.out.println(e.getMessage());
    	}


		
    }}}


