
package mediatheque.application;

import mediatheque.model.*;
import mediatheque.service.ActionDocument;
import mediatheque.service.Mediatheque;

import java.util.Scanner;

public class ApplicationMediatheque {

    // Read a positive integer
    public static int lireEntierPositif(Scanner sc, String message) {

        int valeur = 0;

        do {
            System.out.println(message);

            if (!sc.hasNextInt()) {
                System.out.println("Entrée invalide. Saisissez un entier.");
                sc.nextLine();
                continue;
            }

            valeur = sc.nextInt();
            sc.nextLine();

            if (valeur <= 0) {
                System.out.println("La valeur doit être positive.");
            }

        } while (valeur <= 0);

        return valeur;
    }

    // Read a non-empty string
    public static String lireTexte(Scanner sc, String message) {

        String valeur;

        do {
            System.out.println(message);
            valeur = sc.nextLine().trim();

            if (valeur.isEmpty()) {
                System.out.println("Cette valeur ne peut pas être vide.");
            }

        } while (valeur.isEmpty());

        return valeur;
    }

    // Read and validate an email
    public static String lireEmail(Scanner sc) {

        String email;

        do {
            email = lireTexte(sc, "Saisissez l'adresse e-mail:");

            if (!email.contains("@") || !email.contains(".")) {
                System.out.println("Adresse e-mail invalide.");
            }

        } while (!email.contains("@") || !email.contains("."));

        return email;
    }

    // Read the number of objects to add
    public static int lireQuantite(Scanner sc, String message) {
        return lireEntierPositif(sc, message);
    }

    public static void main(String[] args) {

        Mediatheque mediatheque =
                new Mediatheque("BIBLIOTHÈQUE UNIVERSITAIRE");

        /*
         * Une classe interne anonyme permet de créer directement
         * un objet qui implémente une interface ou hérite d'une classe,
         * sans lui donner de nom.
         *
         * Différence :
         * - Classe interne classique : possède un nom et peut être réutilisée.
         * - Classe interne anonyme : ne possède pas de nom et est
         *   généralement utilisée pour une opération ponctuelle.
         */

        ActionDocument action = new ActionDocument() {

            @Override
            public void executer(Document d) {
                System.out.println(
                        "Consultation du document : " + d.getTitre()
                );
            }
        };

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println(
                    "--------------------"
                            + Mediatheque.getNomMediatheque()
                            + "--------------------"
            );

            System.out.println("-------------------------------MENU-------------------------------");
            System.out.println("1. Ajouter des livres");
            System.out.println("2. Ajouter des revues");
            System.out.println("3. Ajouter des étudiants");
            System.out.println("4. Ajouter des enseignants");
            System.out.println("5. Afficher tous les documents");
            System.out.println("6. Rechercher un document");
            System.out.println("7. Emprunter un document");
            System.out.println("8. Retourner un document");
            System.out.println("9. Afficher les statistiques");
            System.out.println("10. Quitter");
            System.out.println("-----------------------------------------------------------------");

            choice = lireEntierPositif(sc, "Votre choix (1-10) :");

            switch (choice) {

                case 1: {
                    // Add books

                    int quantite = lireQuantite(
                            sc, "Combien de livres souhaitez-vous ajouter?"
                    );

                    for (int i = 0; i < quantite; i++) {

                        System.out.println("\n--- Livre " + (i + 1) + " ---");

                        int code;

                        do {
                            code = lireEntierPositif(
                                    sc, "Saisissez le code du livre:"
                            );

                            if (mediatheque.rechercherDocument(code) != null) {
                                System.out.println("Ce code existe déjà.");
                            }

                        } while (mediatheque.rechercherDocument(code) != null);

                        String titre = lireTexte(
                                sc, "Saisissez le titre:"
                        );

                        int annee = lireEntierPositif(
                                sc, "Saisissez l'année de publication:"
                        );

                        String auteur = lireTexte(
                                sc, "Saisissez le nom de l'auteur:"
                        );

                        int pages = lireEntierPositif(
                                sc, "Saisissez le nombre de pages:"
                        );

                        Livre livre = new Livre(
                                code, titre, annee, true, auteur, pages
                        );

                        mediatheque.addDocument(livre);

                        System.out.println("-----------------------------------------------------------------");
                    }

                    break;
                }

                case 2: {
                    // Add journals

                    int quantite = lireQuantite(
                            sc, "Combien de revues souhaitez-vous ajouter?"
                    );

                    for (int i = 0; i < quantite; i++) {

                        System.out.println("\n--- Revue " + (i + 1) + " ---");

                        int code;

                        do {
                            code = lireEntierPositif(
                                    sc, "Saisissez le code de la revue:"
                            );

                            if (mediatheque.rechercherDocument(code) != null) {
                                System.out.println("Ce code existe déjà.");
                            }

                        } while (mediatheque.rechercherDocument(code) != null);

                        String titre = lireTexte(
                                sc, "Saisissez le titre:"
                        );

                        int annee = lireEntierPositif(
                                sc, "Saisissez l'année de publication:"
                        );

                        int numero = lireEntierPositif(
                                sc, "Saisissez le numéro de la revue:"
                        );

                        String periodicite = lireTexte(
                                sc, "Saisissez la périodicité de la revue:"
                        );

                        Revue revue = new Revue(
                                code, titre, annee, true, numero, periodicite
                        );

                        mediatheque.addDocument(revue);

                        System.out.println("-----------------------------------------------------------------");
                    }

                    break;
                }

                case 3: {
                    // Add students

                    int quantite = lireQuantite(
                            sc, "Combien d'étudiants souhaitez-vous ajouter?"
                    );

                    for (int i = 0; i < quantite; i++) {

                        System.out.println("\n--- Étudiant " + (i + 1) + " ---");

                        int id;

                        do {
                            id = lireEntierPositif(
                                    sc, "Saisissez l'ID de l'étudiant:"
                            );

                            if (mediatheque.searchAdherent(id) != null) {
                                System.out.println("Cet ID existe déjà.");
                            }

                        } while (mediatheque.searchAdherent(id) != null);

                        String nom = lireTexte(sc, "Saisissez le nom:");

                        String prenom = lireTexte(sc, "Saisissez le prénom:");

                        String email = lireEmail(sc);

                        String matricule = lireTexte(
                                sc, "Saisissez le matricule de l'étudiant:"
                        );

                        String specialite = lireTexte(
                                sc, "Saisissez la spécialité de l'étudiant:"
                        );

                        Etudiant etudiant = new Etudiant(
                                id, nom, prenom, email, matricule, specialite
                        );

                        mediatheque.addAdherent(etudiant);

                        System.out.println("-----------------------------------------------------------------");
                    }

                    break;
                }

                case 4: {
                    // Add teachers

                    int quantite = lireQuantite(
                            sc, "Combien d'enseignants souhaitez-vous ajouter?"
                    );

                    for (int i = 0; i < quantite; i++) {

                        System.out.println("\n--- Enseignant " + (i + 1) + " ---");

                        int id;

                        do {
                            id = lireEntierPositif(
                                    sc, "Saisissez l'ID de l'enseignant:"
                            );

                            if (mediatheque.searchAdherent(id) != null) {
                                System.out.println("Cet ID existe déjà.");
                            }

                        } while (mediatheque.searchAdherent(id) != null);

                        String nom = lireTexte(sc, "Saisissez le nom:");

                        String prenom = lireTexte(sc, "Saisissez le prénom:");

                        String email = lireEmail(sc);

                        String departement = lireTexte(
                                sc, "Saisissez le département de l'enseignant:"
                        );

                        Enseignant enseignant = new Enseignant(
                                id, nom, prenom, email, departement
                        );

                        mediatheque.addAdherent(enseignant);

                        System.out.println("-----------------------------------------------------------------");
                    }

                    break;
                }

                case 5: {
                    // Display all documents

                    System.out.println(
                            "----------------------Liste des documents----------------------"
                    );

                    mediatheque.applyAction(action);
                    mediatheque.displayDocuments();

                    System.out.println("-----------------------------------------------------------------");

                    break;
                }

                case 6: {
                    // Search for a document

                    String searchType;

                    do {
                        System.out.println(
                                "----------------------RECHERCHER UN DOCUMENT----------------------"
                        );

                        System.out.println("Choisissez le type de document :");
                        System.out.println("a. Livre");
                        System.out.println("b. Revue");

                        searchType = lireTexte(sc, "Votre choix :");

                        if (!searchType.equalsIgnoreCase("a")
                                && !searchType.equalsIgnoreCase("b")) {
                            System.out.println("Entrée invalide.");
                        }

                    } while (!searchType.equalsIgnoreCase("a")
                            && !searchType.equalsIgnoreCase("b"));

                    int critere;

                    do {
                        System.out.println("Choisissez le critère de recherche :");
                        System.out.println("1. Rechercher par titre");
                        System.out.println("2. Rechercher par code");
                        System.out.println("3. Rechercher par titre et année");

                        critere = lireEntierPositif(sc, "Votre choix :");

                        if (critere < 1 || critere > 3) {
                            System.out.println("Choisissez un nombre entre 1 et 3.");
                        }

                    } while (critere < 1 || critere > 3);

                    Document resultat = null;

                    switch (critere) {

                        case 1: {
                            String titre = lireTexte(
                                    sc, "Saisissez le titre :"
                            );

                            resultat = mediatheque.rechercherDocument(titre);
                            break;
                        }

                        case 2: {
                            int code = lireEntierPositif(
                                    sc, "Saisissez le code :"
                            );

                            resultat = mediatheque.rechercherDocument(code);
                            break;
                        }

                        case 3: {
                            String titre = lireTexte(
                                    sc, "Saisissez le titre :"
                            );

                            int annee = lireEntierPositif(
                                    sc, "Saisissez l'année de publication :"
                            );

                            resultat = mediatheque.rechercherDocument(
                                    titre, annee
                            );

                            break;
                        }
                    }

                    if (resultat == null) {
                        System.out.println("Aucun document trouvé.");
                    } else if (searchType.equalsIgnoreCase("a")
                            && resultat instanceof Livre) {

                        resultat.afficherDetails();

                    } else if (searchType.equalsIgnoreCase("b")
                            && resultat instanceof Revue) {

                        resultat.afficherDetails();

                    } else {
                        System.out.println(
                                "Le document trouvé ne correspond pas au type choisi."
                        );
                    }

                    System.out.println("-----------------------------------------------------------------");

                    break;
                }

                case 7: {
                    // Borrow a document

                    int code = lireEntierPositif(
                            sc, "Saisissez le code du document à emprunter :"
                    );

                    int idAdherent = lireEntierPositif(
                            sc, "Saisissez l'identifiant de l'adhérent :"
                    );

                    mediatheque.borrowDocument(code, idAdherent);

                    System.out.println("--------------------Historique--------------------");

                    mediatheque.afficherHistorique(code);

                    System.out.println("---------------------------------------------------");

                    break;
                }

                case 8: {
                    // Return a document

                    int code = lireEntierPositif(
                            sc, "Saisissez le code du document à retourner:"
                    );

                    mediatheque.returnDocument(code);

                    System.out.println("--------------------Historique--------------------");

                    mediatheque.afficherHistorique(code);

                    System.out.println("---------------------------------------------------");

                    break;
                }

                case 9: {
                    // Display statistics

                    new Mediatheque.Statistiques().afficher(mediatheque);

                    System.out.println("-----------------------------------------------------------------");

                    break;
                }

                case 10: {
                    // Exit the application

                    System.out.println(
                            "Merci d'avoir utilisé notre bibliothèque. Au revoir!"
                    );

                    System.out.println("-----------------------------------------------------------------");

                    break;
                }

                default:
                    System.out.println("Entrée invalide. Choisissez entre 1 et 10.");
            }

        } while (choice != 10);

        sc.close();
    }
}
