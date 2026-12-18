package model;

public class Administrateur extends Utilisateur{
	private String fonction ; 
	
	// Constructor 
	public  Administrateur(String id , String nom, int age , String fonction) {
		super(id,nom,age);
		this.fonction = fonction ;
	}
	
	// Getter 
	public String getFonction() {
		return fonction ;
	}
	
	// Methods 
	@Override
	public String getType() {
		return "Administrateur " ; 
	}
	
	@Override
	public String toString() {
		return super.toString() +
				"  Fonction : " + fonction ; 
	}
}
