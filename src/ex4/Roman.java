package ex4;

public class Roman extends Livre {
	private double prix;

	public Roman( String title, String autteur, int nbrPages, double prix) {
		super( title, autteur, nbrPages);
		this.prix = prix;
	}

	@Override
	public String toString() {
		return "Roman [prix=" + prix + ", toString()=" + super.toString() + "]";
	}

}
