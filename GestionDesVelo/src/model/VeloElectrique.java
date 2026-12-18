package model;

public class VeloElectrique extends Velo{
	private Double autonomie ; 
	
	public VeloElectrique(String idVelo, String marque,
            double tarifHoraire, double autonomie) {

		super(idVelo, marque, tarifHoraire);

		if (!Double.isFinite(autonomie) || autonomie <= 0) {
			throw new IllegalArgumentException(
					"L'autonomie doit etre un nombre positif !");
		}

this.autonomie = autonomie;
}
	
	public Double getAutonomie() {
		return autonomie ;
	}
	@Override
	public String getCategorie() {
		return "Electrique";
	}
	
	@Override
	public String toString() {
		return super.toString() +
				"  Autonomie :" + autonomie +"km"  ;
	}

}
