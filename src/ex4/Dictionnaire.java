package ex4;

public class Dictionnaire extends Document {

	private String langue;

	public Dictionnaire(String title, String langue) {
		super( title);
		this.langue = langue;
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return super.toString() + " Dictionnaire [langue=" + langue + "]";
	}

}
