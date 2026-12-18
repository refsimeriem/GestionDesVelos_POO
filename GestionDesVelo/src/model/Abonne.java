package model;
import exceptions.AgeInvalideException;

public class Abonne extends Utilisateur{
	
	private String typeAbonnement ;
	private Double solde ; 
		
		// Constructor
	public Abonne(String id, String nom, int age,
            String typeAbonnement, Double solde)
            throws AgeInvalideException {

		super(id, nom, age);

  // Check minimum age
		if (age < 18) {
			throw new AgeInvalideException(
					"Erreur : l'abonne doit avoir au moins 18 ans !");
		}

  // Check subscription type
		if (typeAbonnement == null || typeAbonnement.trim().isEmpty()) {
			throw new IllegalArgumentException(
          "Le type d'abonnement ne peut pas etre vide !");
  }

  // Check balance
		if (solde == null || !Double.isFinite(solde) || solde < 0) {
			throw new IllegalArgumentException(
          "Le solde doit etre un nombre positif ou nul !");
  }

		this.typeAbonnement = typeAbonnement.trim();
		this.solde = solde;
}
		public String getTypeAbonnement() {
	        return typeAbonnement ; 
	    }
		public Double getSolde() {
	        return solde ; 
	    }

		public void debiter(double montant)
		        throws exceptions.SoldeInsuffisantException {

		    if (!Double.isFinite(montant) || montant <= 0) {
		        throw new IllegalArgumentException(
		            "Le montant doit etre un nombre positif !");
		    }

		    if (solde < montant) {
		        throw new exceptions.SoldeInsuffisantException(
		            "Solde insuffisant ! Votre solde est : "
		            + solde + " DA"
		        );
		    }

		    solde -= montant;
		}
		public void crediter(double montant) {

		    if (!Double.isFinite(montant) || montant <= 0) {
		        throw new IllegalArgumentException(
		            "Le montant doit etre un nombre positif !");
		    }

		    solde += montant;
		}
		
		// Methods 
		@Override
		public String getType() {
			return "Abonne" ; 
		}
		
		@Override
		public String toString() {
			return super.toString() +
					"  Abonnement : " + typeAbonnement +
					"  Solde est : " + solde + "DA" ;
		}
	}


