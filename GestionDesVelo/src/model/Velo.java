package model;
import exceptions.VeloIndisponibleException;

public abstract class Velo implements java.io.Serializable {
	private static final long serialVersionUID = 1L;
	private String idVelo ;
	private String marque;
	private boolean disponible ;
	private Double tarifHoraire; 
	
	// Store the subscriber currently renting the bike
    private String idAbonne;
	
	// Constructor
    public Velo(String idVelo, String marque, Double tarifHoraire) {

        // Check bike ID
        if (idVelo == null || idVelo.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "L'ID du velo ne peut pas etre vide !");
        }

        // Check brand
        if (marque == null || marque.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "La marque du velo ne peut pas etre vide !");
        }

        // Check hourly price
        if (tarifHoraire == null ||
            !Double.isFinite(tarifHoraire) ||
            tarifHoraire <= 0) {

            throw new IllegalArgumentException(
                "Le tarif horaire doit etre un nombre positif !");
        }

        this.idVelo = idVelo.trim();
        this.marque = marque.trim();
        this.disponible = true;
        this.tarifHoraire = tarifHoraire;
        this.idAbonne = null;
    }
	
	// Getter 
		public String getIdVelo() {
			return idVelo ;
		}
		public String getMarque() {
			return marque ;
		}
		public boolean getDisponible() {
			return disponible ;
		}
		public Double getTarifHoraire() {
			return tarifHoraire ;
		}
		public String getIdAbonne() {
			return idAbonne ;
		}
		
		
	// Methods
	public abstract String getCategorie() ;
	
	// Rent a bike 
	public void louer(String idAbonne)throws VeloIndisponibleException {
		
		if(!disponible) {
			throw new VeloIndisponibleException ("Ce velo est deja loue !");
		}
		disponible = false ; 
		this.idAbonne = idAbonne ;
	}
	
	//Return a bike 
	public void retourner() {
		
		if(disponible) {
			throw new IllegalStateException ("Ce velo est disponible !");
		}
		disponible = true ;
		idAbonne = null ; 
	}
	
	@Override 
	public String toString() {
		return  "Id : " + idVelo + 
				"  marque : " + marque +
				"  disponible " + disponible +
				"  tarif Horaire " + tarifHoraire + " DA" ;
	}
}
