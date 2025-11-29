package ex4;

public class Document  {
	private static int compteur = 0;
	protected int numEnreg;
	protected String title;

	public Document(String title) {
		 
		this.numEnreg =++ compteur;
		this.title = title;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getNumEnreg() {
		return numEnreg;
	}

	@Override
	public String toString() {
		return "Document [numEnreg=" + numEnreg + ", title=" + title + "]";
	}

}
