package ex4;

public class Revue extends Document {

	private String mois;
	private int annee;

	public Revue( String title, String mois, int annee) {
		super( title);
		this.mois = mois;
		this.annee = annee;
	}

	@Override
	public String toString() {
		return "Revue [mois=" + mois + ", annee=" + annee + ", toString()=" + super.toString() + "]";
	}

}
