package model;

public class VeloToutTerrain extends Velo{
	private double tailleRoue ;
	
	public VeloToutTerrain(String idVelo, String marque,
            Double tarifHoraire, Double tailleRoue) {

		super(idVelo, marque, tarifHoraire);

		if (tailleRoue == null ||
				!Double.isFinite(tailleRoue) ||
				tailleRoue <= 0) {

			throw new IllegalArgumentException(
					"La taille de roue doit etre un nombre positif !");
		}

		this.tailleRoue = tailleRoue;
	}
	public Double getTailleRoue() {
		return tailleRoue ;
	}
	@Override
	public String getCategorie() {
		return "Tout Terrain";
	}
	
	@Override
	public String toString() {
		return super.toString() +
				"  taille Roue :" + tailleRoue  ;
	}
}
