package model;


public class VeloClassique extends Velo {
	
	private String typeFreinage ;
	
	public VeloClassique(String idVelo, String marque,
            double tarifHoraire, String typeFreinage) {

		super(idVelo, marque, tarifHoraire);

		if (typeFreinage == null || typeFreinage.trim().isEmpty()) {
			throw new IllegalArgumentException(
					"Le type de freinage ne peut pas etre vide !");
		}

this.typeFreinage = typeFreinage.trim();
}
	public String getTypeFreinage() {
		return typeFreinage ;
	}
	@Override
	public String getCategorie() {
		return "Classique";
	}
	
	@Override
	public String toString() {
		return super.toString() +
				"  type freinage :" + typeFreinage  ;
	}
}
