package model;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import exceptions.UtilisateurDejaExistantException;
import exceptions.VeloDejaExistantException;
import exceptions.VeloIntrouvableException;
import exceptions.StationDejaExistanteException; 
import exceptions.StationIntrouvableException;
import exceptions.SoldeInsuffisantException;
import exceptions.VeloIndisponibleException;
import exceptions.StationPleineException;

public class SystemeVelos implements java.io.Serializable {
	private static final long serialVersionUID = 1L;
	private Map<String, Utilisateur> utilisateurs ;
	private Map<String, Velo> velos ;
	private Map<String, Station> stations ;
	
	public SystemeVelos() {
		
		utilisateurs = new HashMap<>();
		velos = new HashMap<>();
		stations = new HashMap<>(); 
	}
	private void verifierId(String id, String type) {

	    if (id == null || id.trim().isEmpty()) {
	        throw new IllegalArgumentException(
	            "L'ID " + type + " ne peut pas etre vide !");
	    }
	}
	
	public void ajouterUtilisateur(Utilisateur u)
	        throws UtilisateurDejaExistantException {
		if (u == null) {
		    throw new IllegalArgumentException(
		        "L'utilisateur ne peut pas etre null !");
		}

	    // Check whether the user already exists
	    if (utilisateurs.containsKey(u.getId())) {

	        throw new UtilisateurDejaExistantException(
	            "Erreur : cet utilisateur existe deja !"
	        );
	    }

	    // Add the user
	    utilisateurs.put(u.getId(), u);

	    System.out.println("Utilisateur ajoute avec succes !");
	}
	
	// Search for a user
	public Utilisateur rechercherUtilisateur(String id) {
		verifierId(id, "recherche");
	    return utilisateurs.get(id.trim());
	}
	
	// Delete a user safely
	public void supprimerUtilisateur(String id) {
		verifierId(id, "utilisateur");
		id = id.trim();
	    // 1. Check whether the user exists
	    Utilisateur utilisateur = utilisateurs.get(id);

	    if (utilisateur == null) {
	        System.out.println("Utilisateur introuvable !");
	        return;
	    }

	    // 2. Check whether this user has a rented bicycle
	    for (Velo velo : velos.values()) {

	        if (!velo.getDisponible()
	                && id.equals(velo.getIdAbonne())) {

	            throw new IllegalStateException(
	                "Impossible de supprimer cet utilisateur : "
	                + "il possede encore un velo en location !"
	            );
	        }
	    }

	    // 3. Delete the user
	    utilisateurs.remove(id);

	    System.out.println("Utilisateur supprime avec succes !");
	}
	// Display user 

	public void afficherUtilisateurs() {

    System.out.println("\n--- LISTE DES UTILISATEURS ---");

    if (utilisateurs.isEmpty()) {

        System.out.println("Aucun utilisateur.");

    } else {

        for (Utilisateur u : utilisateurs.values()) {
            System.out.println(u);
        }
    }
    
}
	public List<Utilisateur> getListeUtilisateurs() {
        return new ArrayList<>(utilisateurs.values());
    }

	// Add bike
	public void ajouterVelo(Velo v)
        throws VeloDejaExistantException {
		if (v == null) {
		    throw new IllegalArgumentException(
		        "Le velo ne peut pas etre null !");
		}

		if (velos.containsKey(v.getIdVelo())) {

			throw new VeloDejaExistantException(
            "Erreur : ce velo existe deja !"
        );
    }

    velos.put(v.getIdVelo(), v);

    System.out.println("Velo ajoute avec succes !");
}
	// Search for a bicycle
	public Velo rechercherVelo(String id) {
		verifierId(id, "recherche");

	    return velos.get(id.trim());
	}
	
	// Delete a bike 
	public void supprimerVelo(String idVelo)
	        throws VeloIntrouvableException {
		verifierId(idVelo, "velo");
		idVelo = idVelo.trim();

	    Velo v = velos.get(idVelo);

	    // Check if the bike exists
	    if (v == null) {
	        throw new VeloIntrouvableException("Velo introuvable !");
	    }

	    // A rented bike cannot be deleted
	    if (!v.getDisponible()) {
	        throw new IllegalStateException(
	            "Impossible de supprimer ce velo : il est actuellement loue !"
	        );
	    }

	    // Delete the bike
	    velos.remove(idVelo);

	    System.out.println("Velo supprime avec succes !");
	}


	
	// Display bike 

	public void afficherVelos() {

    System.out.println("\n---LISTE DES VELOS ---");

    if (velos.isEmpty()) {

        System.out.println("Aucun velo disponible.");

    } else {

        for (Velo v : velos.values()) {
            System.out.println(v);
        }
    }
}
	public List<Velo> getListeVelos() {
	    return new ArrayList<>(velos.values());
	}
	// Add station 

	public void ajouterStation(Station s)
        throws StationDejaExistanteException {
		if (s == null) {
		    throw new IllegalArgumentException(
		        "La station ne peut pas etre null !");
		}

    if (stations.containsKey(s.getIdStation())) {

        throw new StationDejaExistanteException(
            "Erreur : cette station existe deja !"
        );
    }

    stations.put(s.getIdStation(), s);

    System.out.println("Station ajoutee avec succes !");
}
	public List<Station> getListeStations() {
	    return new ArrayList<>(stations.values());
	}

	// Search for station 
	public Station rechercherStation(String id) {
		verifierId(id, "recherche");

	    return stations.get(id.trim());
	}
	// Delete a station safely
	public void supprimerStation(String id)
	        throws StationIntrouvableException {
		verifierId(id, "station");
		id = id.trim();

	    Station station = stations.get(id);

	    // Check if station exists
	    if (station == null) {
	        throw new StationIntrouvableException(
	            "Erreur : station introuvable !"
	        );
	    }

	    // Check if station contains bicycles
	    if (!station.getVelos().isEmpty()) {
	        throw new IllegalStateException(
	            "Impossible de supprimer cette station : "
	            + "elle contient encore des velos !"
	        );
	    }

	    // Delete the empty station
	    stations.remove(id);

	    System.out.println("Station supprimee avec succes !");
	}
	
	// Display station 

	public void afficherStations() {

    System.out.println("\n--- LISTE DES STATIONS ---");

    if (stations.isEmpty()) {

        System.out.println("Aucune station disponible.");

    } else {

        for (Station s : stations.values()) {

            System.out.println(s);
        }
    }
}
	// Add a bicycle to a station safely
	public void ajouterVeloAStation(String idStation, String idVelo)
	        throws StationIntrouvableException,
	               VeloIntrouvableException,
	               StationPleineException {

	    // 1. Find the station
	    Station station = stations.get(idStation);

	    if (station == null) {
	        throw new StationIntrouvableException(
	            "Station introuvable !"
	        );
	    }

	    // 2. Find the bicycle
	    Velo velo = velos.get(idVelo);

	    if (velo == null) {
	        throw new VeloIntrouvableException(
	            "Velo introuvable !"
	        );
	    }

	    // 3. Check whether the bicycle is already assigned
	    for (Station s : stations.values()) {

	        if (s.getVelos().contains(velo)) {
	            throw new IllegalStateException(
	                "Ce velo appartient deja a une station !"
	            );
	        }
	    }

	    // 4. Add the bicycle to the station
	    station.ajouterVelo(velo);

	    System.out.println(
	        "Velo ajoute a la station avec succes !"
	    );
	}

	public void louerVelo(String idAbonne, String idVelo,
                      double nombreHeures)
        throws SoldeInsuffisantException,
               VeloIndisponibleException,
               VeloIntrouvableException {
		verifierId(idAbonne, "abonne");
	    verifierId(idVelo, "velo");
    // 1. Check rental duration
		if (!Double.isFinite(nombreHeures) || nombreHeures <= 0) {
		    throw new IllegalArgumentException(
		        "La duree doit etre un nombre positif et valide !");
		}

    // 2. Find the subscriber
    Utilisateur utilisateur = utilisateurs.get(idAbonne);

    if (!(utilisateur instanceof Abonne)) {
        throw new IllegalArgumentException(
            "Abonne introuvable !"
        );
    }

    Abonne abonne = (Abonne) utilisateur;

    // 3. Find the bicycle
    Velo velo = velos.get(idVelo);

    if (velo == null) {
        throw new VeloIntrouvableException(
            "Velo introuvable !"
        );
    }

    // 4. Check availability
    if (!velo.getDisponible()) {
        throw new VeloIndisponibleException(
            "Ce velo est deja loue !"
        );
    }

    // 5. Calculate the rental cost
    double cout = velo.getTarifHoraire() * nombreHeures;

    // 6. Deduct the balance
    abonne.debiter(cout);

    // 7. Register the rental
    velo.louer(idAbonne);

    System.out.println("Location effectuee avec succes !");
    System.out.println("Cout : " + cout + " DA");
    System.out.println("Nouveau solde : " +
                       abonne.getSolde() + " DA");
}

	public void retournerVelo(String idVelo)
        throws VeloIntrouvableException {

    // Find bicycle
    Velo velo = velos.get(idVelo);

    if (velo == null) {
        throw new VeloIntrouvableException(
            "Velo introuvable !"
        );
    }

    // Check whether it is rented
    if (velo.getDisponible()) {
        throw new IllegalStateException(
            "Ce velo n'est pas actuellement loue !"
        );
    }

    // Return bicycle
    velo.retourner();

    System.out.println("Retour effectue avec succes !");
    System.out.println("Le velo est maintenant disponible.");
}


}
