package app;
import model.Station;
import model.Velo;
import model.VeloClassique; 
import model.VeloElectrique;
import model.VeloToutTerrain; 
import exceptions.StationPleineException;
import exceptions.VeloIntrouvableException;
public class TestStation {

	public static void main(String[] args) throws StationPleineException, VeloIntrouvableException{
		Station s1 = new Station("S001",
	            "Station Centre",
	            "Bab Ezzouar",
	            3);
		Velo v1 = new VeloClassique("V001", "Decathlon", 100.00, "Disque");
		Velo v2 = new VeloElectrique("V002","xiomie",200.00,60.00);
		Velo v3 = new VeloToutTerrain("V003","Trek", 180.00, 29.00);
		
		// add to station 
		s1.ajouterVelo(v1);
		s1.ajouterVelo(v2);
		s1.ajouterVelo(v3);
		
		// Display station
        System.out.println(s1);

        // Display bicycles
        System.out.println("\n--VELOS --");
        s1.afficherVelos();

        // Check capacity
        System.out.println("\nStation pleine: "
                           + s1.estPleine());

        // Remove a bicycle
        s1.retirerVelo("V001");

        System.out.println("\n---APRES SUPPRESSION ---");
        System.out.println(s1);

        // Check if empty
        System.out.println("Station vide: "
                           + s1.estVide());
        //test exception 
        Station petiteStation = new Station(
        	    "S002", "Station Test", "Alger", 1
        	);

        	petiteStation.ajouterVelo(v1);

        	try {
        	    petiteStation.ajouterVelo(v2);

        	} catch (StationPleineException e) {

        	    System.out.println(e.getMessage());
        	}
    }

		
	}


