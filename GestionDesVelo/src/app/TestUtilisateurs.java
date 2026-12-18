package app;
import model.Abonne;
import model.Administrateur;
import model.Utilisateur;
import exceptions.AgeInvalideException;

public class TestUtilisateurs {

	public static void main(String[] args) throws AgeInvalideException {
		Utilisateur u1 = new Utilisateur ("11A","Hasna",21);
		Abonne A1 = new Abonne ("A001", "Sarah", 22,"Mensuel" ,2000.00);
		Administrateur Admin = new Administrateur("011","Meriem",21,"Gestionnaire");
		
		System.out.println("--utilisateur--");
		System.out.println(u1);
		
		System.out.println("--Abonne--");
		System.out.println(A1);
		
		System.out.println("--Administrateur--");
		System.out.println(Admin);
		
		
	}

}
