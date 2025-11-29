package ex4;

public class Manuel extends Livre {
	private String niveau;

	public Manuel( String title, String autteur, int nbrPages, String niveau) {
		super( title, autteur, nbrPages);
		this.niveau = niveau;
	}

	@Override
	public String toString() {
		return "Manuel [niveau=" + niveau + ", toString()=" + super.toString() + "]";
	}

}
