package model;
import java.util.*;
import exceptions.StationPleineException;
import exceptions.VeloIntrouvableException;

public class Station implements java.io.Serializable {
	private static final long serialVersionUID = 1L;
	private String idStation ;
	private String nom ;
	private String adresse ;
	private int capacite ;
	
	// Set of bicycles
    private Set<Velo> velos;
	
	//Constructor 
    public Station(String idStation, String nom,
            String adresse, int capacite) {

 // Check station ID
    	if (idStation == null || idStation.trim().isEmpty()) {
    		throw new IllegalArgumentException(
         "L'ID de la station ne peut pas etre vide !");
    	}

 // Check station name
    	if (nom == null || nom.trim().isEmpty()) {
    		throw new IllegalArgumentException(
         "Le nom de la station ne peut pas etre vide !");
    	}

 // Check address
    	if (adresse == null || adresse.trim().isEmpty()) {
    		throw new IllegalArgumentException(
         "L'adresse ne peut pas etre vide !");
    	}

 // Check capacity
    	if (capacite <= 0) {
    		throw new IllegalArgumentException(
         "La capacite doit etre superieure a zero !");
    	}

    	this.idStation = idStation.trim();
    	this.nom = nom.trim();
    	this.adresse = adresse.trim();
    	this.capacite = capacite;
    	this.velos = new HashSet<>();
    }
     // Getters
        public String getIdStation() {
            return idStation;
        }

        public String getNom() {
            return nom;
        }

        public String getAdresse() {
            return adresse;
        }

        public int getCapacite() {
            return capacite;
        }

        public Set<Velo> getVelos() {
            return Collections.unmodifiableSet(velos);
        }
        
     // Check if station is full
        public boolean estPleine() {
            return velos.size() >= capacite;
        }

      // Check if station is empty
        public boolean estVide() {
            return velos.isEmpty();
        }

       //  Add a bicycle
        public void ajouterVelo(Velo v) throws StationPleineException{
        	if (v == null) {
        	    throw new IllegalArgumentException(
        	        "Le velo ne peut pas etre null !");
        	}

            if (estPleine()) {
                throw new StationPleineException(
                    "La station est pleine !"
                );
            }

            if (!v.getDisponible()) {
                throw new IllegalStateException(
                    "Ce velo est deja loue !"
                );
            }

            velos.add(v);
        }

        // Remove a bicycle by ID
        public void retirerVelo(String idVelo) throws VeloIntrouvableException {

            Velo veloTrouve = null;

            for (Velo v : velos) {
                if (v.getIdVelo().equals(idVelo)) {
                    veloTrouve = v;
                    break;
                }
            }

            if (veloTrouve == null) {
            	throw new VeloIntrouvableException(
                        "Erreur : velo introuvable dans cette station !"
                    );
            }

            velos.remove(veloTrouve);
        }

        // 8. Display bicycles
        public void afficherVelos() {

            if (estVide()) {
                System.out.println("La station est vide !");
                return;
            }

            for (Velo v : velos) {
                System.out.println(v);
            }
        }

        // 9. Display station information
        @Override
        public String toString() {

            return "ID: " + idStation +
                   ", Nom: " + nom +
                   ", Adresse: " + adresse +
                   ", Capacite: " + capacite +
                   ", Nombre de velos: " + velos.size();
        }
	
}
