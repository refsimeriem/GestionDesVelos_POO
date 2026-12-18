package model;

public class Utilisateur implements java.io.Serializable {
	
	private String id;
	private String nom;
	private int age;
	
	// Constructor
	public Utilisateur(String id, String nom, int age) {

	    // Check ID
	    if (id == null || id.trim().isEmpty()) {
	        throw new IllegalArgumentException("L'ID ne peut pas etre vide !");
	    }

	    // Check name
	    if (nom == null || nom.trim().isEmpty()) {
	        throw new IllegalArgumentException("Le nom ne peut pas etre vide !");
	    }

	    // Check age
	    if (age <= 0) {
	        throw new IllegalArgumentException("L'age doit etre positif !");
	    }

	    this.id = id.trim();
	    this.nom = nom.trim();
	    this.age = age;
	}
	// Getter 
	public String getId() {
        return id;
    }
	public String getNom() {
        return nom;
    }
	public int getAge() {
        return age;
    }
	// Methods 
	public String getType() {
		return "Utilisateur" ; 
	}
	
	@Override
	public String toString() {
		return "ID : " + id +
				"  Nom : " + nom +
				"  Age : " + age +
				"  Type : " + getType() ;
	}
}
