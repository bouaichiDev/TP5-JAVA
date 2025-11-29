package ex4;

import java.util.Scanner;
 

public class TestBibliotheque {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		// Lire la capacité de la bibliothèque
		System.out.print("Entrez la capacité de la bibliothèque (nombre de documents): ");
		int n = scanner.nextInt();
		scanner.nextLine(); // Consommer le retour à la ligne

		// Créer la bibliothèque
		Bibliotheque biblio = new Bibliotheque(n);

		// Initialiser avec deux documents
//		System.out.println("\n=== Initialisation de la bibliothèque ===");
//		Document doc1 = new Roman("Le Petit Prince", "Antoine de Saint-Exupéry", 96, 12.50);
//		Document doc2 = new Revue("Science et Vie", "Novembre", 2025);
//
//		biblio.ajouter(doc1);
//		biblio.ajouter(doc2);
//		System.out.println("Deux documents initiaux ajoutés avec succès.\n");

		// Menu principal
		boolean quitter = false;

		while (!quitter) {
			afficherMenu();
			int choix = scanner.nextInt();
			scanner.nextLine(); // Consommer le retour à la ligne

			switch (choix) {
			case 1:
				ajouterDocument(biblio, scanner);
				break;
			case 2:
				biblio.afficherDocuments();
				break;
			case 3:
				supprimerDocument(biblio, scanner);
				break;
			case 4:
				rechercherDocument(biblio, scanner);
				break;
			case 5:
				biblio.afficherAuteurs();
				break;
			case 6:
				System.out.println(biblio);
				break;
			case 0:
				quitter = true;
				System.out.println("Au revoir!");
				break;
			default:
				System.out.println("Choix invalide. Veuillez réessayer.");
			}

			if (!quitter) {
				System.out.println("\nAppuyez sur Entrée pour continuer...");
				scanner.nextLine();
			}
		}

		scanner.close();
	}

	private static void afficherMenu() {
		System.out.println("\n╔════════════════════════════════════════╗");
		System.out.println("║   MENU - GESTION DE BIBLIOTHÈQUE      ║");
		System.out.println("╚════════════════════════════════════════╝");
		System.out.println("1. Ajouter un document");
		System.out.println("2. Afficher tous les documents");
		System.out.println("3. Supprimer un document");
		System.out.println("4. Rechercher un document par numéro");
		System.out.println("5. Afficher les auteurs");
		System.out.println("6. Afficher les informations de la bibliothèque");
		System.out.println("0. Quitter");
		System.out.print("\nVotre choix: ");
	}

	private static void ajouterDocument(Bibliotheque biblio, Scanner scanner) {
		System.out.println("\n=== Ajouter un document ===");
		System.out.println("Type de document:");
		System.out.println("1. Roman");
		System.out.println("2. Manuel");
		System.out.println("3. Revue");
		System.out.println("4. Dictionnaire");
		System.out.print("Votre choix: ");

		int type = scanner.nextInt();
		scanner.nextLine();

		System.out.print("Titre: ");
		String titre = scanner.nextLine();

		Document doc = null;

		switch (type) {
		case 1: // Roman
			System.out.print("Auteur: ");
			String auteurRoman = scanner.nextLine();
			System.out.print("Nombre de pages: ");
			int pagesRoman = scanner.nextInt();
			System.out.print("Prix: ");
			double prix = scanner.nextDouble();
			scanner.nextLine();
			doc = new Roman(titre, auteurRoman, pagesRoman, prix);
			break;

		case 2: // Manuel
			System.out.print("Auteur: ");
			String auteurManuel = scanner.nextLine();
			System.out.print("Nombre de pages: ");
			int pagesManuel = scanner.nextInt();
			scanner.nextLine();
			System.out.print("Niveau: ");
			String niveau = scanner.nextLine();
			doc = new Manuel(titre, auteurManuel, pagesManuel, niveau);
			break;

		case 3: // Revue
			System.out.print("Mois: ");
			String mois = scanner.nextLine();
			System.out.print("Année: ");
			int annee = scanner.nextInt();
			scanner.nextLine();
			doc = new Revue(titre, mois, annee);
			break;

		case 4: // Dictionnaire
			System.out.print("Langue: ");
			String langue = scanner.nextLine();
			doc = new Dictionnaire(titre, langue);
			break;

		default:
			System.out.println("Type invalide!");
			return;
		}

		if (biblio.ajouter(doc)) {
			System.out.println("✓ Document ajouté avec succès!");
		} else {
			System.out.println("✗ Échec de l'ajout du document.");
		}
	}

	private static void supprimerDocument(Bibliotheque biblio, Scanner scanner) {
		System.out.println("\n=== Supprimer un document ===");
		System.out.print("Entrez le numéro d'enregistrement du document à supprimer: ");
		int numEnreg = scanner.nextInt();
		scanner.nextLine();

		Document doc = biblio.document(numEnreg);
		if (doc != null) {
			System.out.println("Document trouvé: " + doc);
			System.out.print("Confirmer la suppression? (o/n): ");
			String confirmation = scanner.nextLine();

			if (confirmation.equalsIgnoreCase("o") || confirmation.equalsIgnoreCase("oui")) {
				if (biblio.supprimer(doc)) {
					System.out.println("✓ Document supprimé avec succès!");
				} else {
					System.out.println("✗ Échec de la suppression.");
				}
			} else {
				System.out.println("Suppression annulée.");
			}
		} else {
			System.out.println("✗ Aucun document trouvé avec ce numéro.");
		}
	}

	private static void rechercherDocument(Bibliotheque biblio, Scanner scanner) {
		System.out.println("\n=== Rechercher un document ===");
		System.out.print("Entrez le numéro d'enregistrement: ");
		int numEnreg = scanner.nextInt();
		scanner.nextLine();

		Document doc = biblio.document(numEnreg);
		if (doc != null) {
			System.out.println("✓ Document trouvé:");
			System.out.println(doc);
		} else {
			System.out.println("✗ Aucun document trouvé avec ce numéro.");
		}
	}
}