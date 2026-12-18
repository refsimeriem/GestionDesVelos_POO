package app;
import model.Velo;
import model.VeloClassique; 
import model.VeloElectrique;
import model.VeloToutTerrain; 
import exceptions.VeloIndisponibleException;

public class TestVelo {

	public static void main(String[] args) throws VeloIndisponibleException {
		Velo v1 = new VeloClassique("V001", "Decathlon", 100.00, "Disque");
		Velo v2 = new VeloElectrique("V002","xiomie",200.00,60.00);
		Velo v3 = new VeloToutTerrain("V003","Trek", 180.00, 29.00);
		
		Velo[] velos = {v1,v2,v3};
		System.out.println("--- LISTE DES VELOS ---");

        for (Velo v : velos) {
            System.out.println(v);
        }

        // Rent a bike
        System.out.println("\n-- LOCATION --");

        v1.louer("A001");

        System.out.println("Bike rented successfully!");
        System.out.println("Available: " + v1.getDisponible());

        // Return the bike
        System.out.println("\n-- RETOUR --");

        v1.retourner();

        System.out.println("Bike returned successfully!");
        System.out.println("Available: " + v1.getDisponible());
    
        try {
            v1.louer("A001");

        } catch (VeloIndisponibleException e) {

            System.out.println(e.getMessage());
        }
	}

}
