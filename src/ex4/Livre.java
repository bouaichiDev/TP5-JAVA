package ex4;

public class Livre extends Document {
	protected String auteur;
	protected int nbrPages;

	public Livre(String title, String autteur, int nbrPages) {
		super(title);
		this.auteur = autteur;
		this.nbrPages = nbrPages;
	}

	public String getAuteur() {
		return this.auteur;
	}

	@Override
	public String toString() {
		return "Livre [autteur=" + auteur + ", nbrPages=" + nbrPages + ", toString()=" + super.toString() + "]";
	}

}
