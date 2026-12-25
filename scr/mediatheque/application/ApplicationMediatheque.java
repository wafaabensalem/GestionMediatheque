package mediatheque.application;
import mediatheque.model.*;
import mediatheque.service.ActionDocument;
import mediatheque.service.Mediatheque;

import java.util.Scanner;

public class ApplicationMediatheque{
    public static void main (String[] args) {
        Mediatheque mediatheque = new Mediatheque("BIBLIOTHÈQUE UNIVERSITAIRE");
        /*Une classe interne anonyme permet de créer directement un objet qui implémente une interface ou hérite d’une classe, sans lui donner de nom.

         Différence :
      - Classe interne classique : possède un nom et peut être réutilisée plusieurs fois.
      - Classe interne anonyme : ne possède pas de nom et est généralement utilisée pour une seule opération ponctuelle.*/


        ActionDocument action = new ActionDocument() {

            @Override
            public void executer(Document d) {
                System.out.println("Consultation du document : " + d.getTitre());
            }

        };

        Scanner sc = new Scanner(System.in);
        int choice = 0;
        do {

            System.out.println("--------------------BIBLIOTHÈQUE UNIVERSITAIRE--------------------");
            System.out.println("-------------------------------MENU-------------------------------");
            System.out.println("1. Ajouter Livres");
            System.out.println("2. Ajouter Revues");
            System.out.println("3. Ajouter Étudiants");
            System.out.println("4. Ajouter Enseignants");
            System.out.println("5. Afficher tous les documents");
            System.out.println("6. Rechercher un document");
            System.out.println("7. Emprunter un document");
            System.out.println("8. Retourner un document");
            System.out.println("9. Afficher les statistiques");
            System.out.println("10. Quitter");
            System.out.println("-----------------------------------------------------------------");

            do{
                System.out.println("Votre choix (1-10) :");
                if (!sc.hasNextInt()) {
                    System.out.println("Entrée invalide.");
                    sc.nextLine();
                } else {
                    break;
                }

            }while (true);




            choice = sc.nextInt();
            sc.nextLine();
            int check;

            switch (choice) {
                case 1: /* Add a book */
                    int AddBook = 0;
                    do {
                        System.out.println("Combien de livres souhaitez-vous ajouter?");
                        if (!sc.hasNextInt()) {
                            System.out.println("Entrée invalide.");
                            sc.nextLine();
                            continue;
                        }
                        AddBook = sc.nextInt();
                        sc.nextLine();
                        if (AddBook <= 0) {
                            System.out.println("Entrée invalide.");
                        }

                    } while (AddBook <= 0);



                    for (int i = 0; i < AddBook; i++) {

                        int CodeBook = 0;

                        do { check = 1;
                            System.out.println("Saisissez le code du livre:");

                            if (!sc.hasNextInt()) {
                                System.out.println("Entrée invalide.");
                                sc.nextLine();
                                check = 0;
                                continue;
                            }

                            CodeBook = sc.nextInt();
                            sc.nextLine();

                            if (CodeBook <= 0) {
                                System.out.println("Entrée invalide.");
                                check = 0;
                            }
                            else if (mediatheque.rechercherDocument(CodeBook) != null){
                                System.out.println("Exist déjà.");
                                check = 0;
                            }

                        } while (check == 0);

                        String TitleBook;

                        do {
                            System.out.println("Saisissez le titre:");
                            TitleBook = sc.nextLine().trim();

                            if (TitleBook.isEmpty()) {
                                System.out.println("Le titre ne peut pas être vide.");
                            }

                        } while (TitleBook.isEmpty());

                        int YearBook = 0;

                        do {
                            System.out.println("Saisissez l'année de publication:");

                            if (!sc.hasNextInt()) {
                                System.out.println("Entrée invalide.");
                                sc.nextLine();
                                continue;
                            }

                            YearBook = sc.nextInt();
                            sc.nextLine();

                            if (YearBook <= 0) {
                                System.out.println("Entrée invalide.");
                            }

                        } while (YearBook <= 0);

                        String AuthorBook;

                        do {
                            System.out.println("Saisissez le nom de l'auteur:");
                            AuthorBook = sc.nextLine().trim();

                            if (AuthorBook.isEmpty()) {
                                System.out.println("Le nom de l'auteur ne peut pas être vide.");
                            }

                        } while (AuthorBook.isEmpty());

                        int PagesBook = 0;

                        do {
                            System.out.println("Saisissez le nombre de pages:");

                            if (!sc.hasNextInt()) {
                                System.out.println("Entrée invalide.");
                                sc.nextLine();
                                continue;
                            }

                            PagesBook = sc.nextInt();
                            sc.nextLine();

                            if (PagesBook <= 0) {
                                System.out.println("Entrée invalide.");
                            }

                        } while (PagesBook <= 0);

                        Livre book = new Livre(
                                CodeBook,
                                TitleBook,
                                YearBook,
                                true,
                                AuthorBook,
                                PagesBook
                        );
                        mediatheque.addDocument(book);
                        System.out.println("-----------------------------------------------------------------");


                    }

                    break;
                case 2:/*Add a journal*/
                    int AddJournal = 0;
                    do {
                        System.out.println("Combien de revues souhaitez-vous ajouter?");
                        if (!sc.hasNextInt()) {
                            System.out.println("Entrée invalide.");
                            sc.nextLine();
                            continue;
                        }
                        AddJournal = sc.nextInt();
                        sc.nextLine();
                        if (AddJournal <= 0) {
                            System.out.println("Entrée invalide.");
                        }

                    } while (AddJournal <= 0);



                    for (int i = 0; i < AddJournal; i++) {

                        int CodeJournal = 0;

                        do { check = 1;
                            System.out.println("Saisissez le code de la revue:");

                            if (!sc.hasNextInt()) {
                                System.out.println("Entrée invalide.");
                                sc.nextLine();
                                check = 0;
                                continue;
                            }

                            CodeJournal = sc.nextInt();
                            sc.nextLine();

                            if (CodeJournal <= 0) {
                                System.out.println("Entrée invalide.");
                                check = 0;
                            } else if (mediatheque.rechercherDocument(CodeJournal) != null) {
                                System.out.println("Exist déjà.");
                                check = 0;
                            }

                        } while (check == 0);

                        String TitleJournal;

                        do {
                            System.out.println("Saisissez le titre:");
                            TitleJournal = sc.nextLine().trim();

                            if (TitleJournal.isEmpty()) {
                                System.out.println("Le titre ne peut pas être vide.");
                            }

                        } while (TitleJournal.isEmpty());

                        int YearJournal = 0;

                        do {
                            System.out.println("Saisissez l'année de publication:");

                            if (!sc.hasNextInt()) {
                                System.out.println("Entrée invalide.");
                                sc.nextLine();
                                continue;
                            }

                            YearJournal = sc.nextInt();
                            sc.nextLine();

                            if (YearJournal <= 0) {
                                System.out.println("Entrée invalide.");
                            }

                        } while (YearJournal <= 0);

                        int IssueNumber = 0;

                        do {
                            System.out.println("Saisissez le numéro de la revue:");

                            if (!sc.hasNextInt()) {
                                System.out.println("Entrée invalide.");
                                sc.nextLine();
                                continue;
                            }

                            IssueNumber = sc.nextInt();
                            sc.nextLine();

                            if (IssueNumber <= 0) {
                                System.out.println("Entrée invalide.");
                            }

                        } while (IssueNumber <= 0);


                        String PeriodicityJournal;

                        do {
                            System.out.println("Saisissez la périodicité de la revue:");
                            PeriodicityJournal = sc.nextLine().trim();

                            if (PeriodicityJournal.isEmpty()) {
                                System.out.println("La périodicité ne peut pas être vide.");
                            }

                        } while (PeriodicityJournal.isEmpty());



                        Revue journal = new Revue(
                                CodeJournal,
                                TitleJournal,
                                YearJournal,
                                true,
                                IssueNumber,
                                PeriodicityJournal
                        );
                        mediatheque.addDocument(journal);
                        System.out.println("-----------------------------------------------------------------");
                    }
                    break;
                case 3:/*Add a student*/
                    int AddStd = 0;
                    do {
                        System.out.println("Combien d'étudiants souhaitez-vous ajouter?");
                        if (!sc.hasNextInt()) {
                            System.out.println("Entrée invalide.");
                            sc.nextLine();
                            continue;
                        }
                        AddStd = sc.nextInt();
                        sc.nextLine();
                        if (AddStd <= 0) {
                            System.out.println("Entrée invalide.");
                        }

                    } while (AddStd <= 0);


                    for (int i = 0; i < AddStd; i++) {

                        int IdStd = 0;
                        do { check = 1;
                            System.out.println("Saisissez ID de l'étudiant:");

                            if (!sc.hasNextInt()) {
                                System.out.println("Entrée invalide.");
                                sc.nextLine();
                                check = 0;
                                continue;
                            }

                            IdStd = sc.nextInt();
                            sc.nextLine();

                            if (IdStd <= 0) {
                                System.out.println("Entrée invalide.");
                                check = 0;
                            }

                            else if (mediatheque.searchAdherent(IdStd) != null ){
                                System.out.println("Existe déjà.");
                                check = 0;
                            }

                        } while (check == 0);

                        String NomStd;

                        do {
                            System.out.println("Saisissez le nom:");
                            NomStd = sc.nextLine().trim();

                            if (NomStd.isEmpty()) {
                                System.out.println("Le nom ne peut pas être vide.");
                            }

                        } while (NomStd.isEmpty());

                        String PreStd;

                        do {
                            System.out.println("Saisissez le prénom:");
                            PreStd = sc.nextLine().trim();

                            if (PreStd.isEmpty()) {
                                System.out.println("Le prénom ne peut pas être vide.");
                            }

                        } while (PreStd.isEmpty());

                        String EmailStd;

                        do {
                            System.out.println("Saisissez l'adresse e-mail:");
                            EmailStd = sc.nextLine().trim();

                            if (EmailStd.isEmpty()) {
                                System.out.println("L'adresse e-mail ne peut pas être vide.");
                            }

                        } while (EmailStd.isEmpty());

                        String MatStd;

                        do {
                            System.out.println("Saisissez le matricule de l'étudiant:");
                            MatStd = sc.nextLine().trim();

                            if (MatStd.isEmpty()) {
                                System.out.println("Matricule invalide.");

                            }


                        } while (MatStd.isEmpty());

                        String studentSpecialty;

                        do {
                            System.out.println("Saisissez la spécialité de l'étudiant:");
                            studentSpecialty = sc.nextLine().trim();

                            if (studentSpecialty.isEmpty()) {
                                System.out.println("La spécialité ne peut pas être vide.");
                            }

                        } while (studentSpecialty.isEmpty());

                        Etudiant student = new Etudiant(
                                IdStd,
                                NomStd,
                                PreStd,
                                EmailStd,
                                MatStd,
                                studentSpecialty);

                        mediatheque.addAdherent(student);
                        System.out.println("-----------------------------------------------------------------");

                    }


                    break;
                case 4:/*Add a teacher*/
                    int AddEnsgn = 0;
                    do {
                        System.out.println("Combien d'enseignants souhaitez-vous ajouter?");
                        if (!sc.hasNextInt()) {
                            System.out.println("Entrée invalide.");
                            sc.nextLine();
                            continue;
                        }
                        AddEnsgn = sc.nextInt();
                        sc.nextLine();
                        if (AddEnsgn <= 0) {
                            System.out.println("Entrée invalide.");
                        }

                    } while (AddEnsgn <= 0);


                    for (int i = 0; i < AddEnsgn; i++) {

                        int IdEnsgn = 0;

                        do { check = 1;
                            System.out.println("Saisissez ID de l'enseignant:");

                            if (!sc.hasNextInt()) {
                                System.out.println("Entrée invalide.");
                                sc.nextLine();
                                check = 0;
                                continue;
                            }

                            IdEnsgn = sc.nextInt();
                            sc.nextLine();

                            if (IdEnsgn <= 0) {
                                System.out.println("Entrée invalide.");
                                check = 0;
                            }

                            else if (mediatheque.searchAdherent(IdEnsgn) != null ){
                                System.out.println("Existe déjà.");
                                check = 0;
                            }

                        } while (check == 0);

                        String NomEnsgn;

                        do {
                            System.out.println("Saisissez le nom:");
                            NomEnsgn = sc.nextLine().trim();

                            if (NomEnsgn.isEmpty()) {
                                System.out.println("Le nom ne peut pas être vide.");
                            }

                        } while (NomEnsgn.isEmpty());

                        String PreEnsgn;

                        do {
                            System.out.println("Saisissez le prénom:");
                            PreEnsgn = sc.nextLine().trim();

                            if (PreEnsgn.isEmpty()) {
                                System.out.println("Le prénom ne peut pas être vide.");
                            }

                        } while (PreEnsgn.isEmpty());

                        String EmailEnsgn;

                        do {
                            System.out.println("Saisissez l'adresse e-mail:");
                            EmailEnsgn= sc.nextLine().trim();

                            if (EmailEnsgn.isEmpty()) {
                                System.out.println("L'adresse e-mail ne peut pas être vide.");
                            }

                        } while (EmailEnsgn.isEmpty());

                        String Depart;

                        do {
                            System.out.println("Saisissez le département de l'enseignant:");
                            Depart = sc.nextLine().trim();

                            if (Depart.isEmpty()) {
                                System.out.println("Matricule invalide.");

                            }


                        } while (Depart.isEmpty());

                        Enseignant teacher = new Enseignant(
                                IdEnsgn,
                                NomEnsgn,
                                PreEnsgn,
                                EmailEnsgn,
                                Depart);

                        mediatheque.addAdherent(teacher);
                        System.out.println("-----------------------------------------------------------------");

                    }


                    break;
                case 5:/*Display all documents*/
                    System.out.println("----------------------List des documents----------------------");
                    mediatheque.displayDocuments();
                    System.out.println("-----------------------------------------------------------------");

                    break;

                case 6: /* Search for a document */

                    String searchType;
                    int searchCr = 0;

                    // Choose document type
                    do {
                        System.out.println("----------------------RECHERCHER UN DOCUMENT----------------------");
                        System.out.println("Choisissez le type de document :");
                        System.out.println("a. Livre");
                        System.out.println("b. Revue");
                        System.out.println("Votre choix :");

                        searchType = sc.nextLine().trim();

                        if (!searchType.equalsIgnoreCase("a") &&
                                !searchType.equalsIgnoreCase("b")) {
                            System.out.println("Entrée invalide.");
                        }

                    } while (!searchType.equalsIgnoreCase("a") &&
                            !searchType.equalsIgnoreCase("b"));

                    // Choose search criterion
                    do {
                        System.out.println("Choisissez le critère de recherche :");
                        System.out.println("1. Rechercher par titre");
                        System.out.println("2. Rechercher par code");
                        System.out.println("3. Rechercher par titre et année de publication");
                        System.out.println("Votre choix :");

                        if (!sc.hasNextInt()) {
                            System.out.println("Entrée invalide.");
                            sc.nextLine();
                            continue;
                        }

                        searchCr = sc.nextInt();
                        sc.nextLine();

                        if (searchCr < 1 || searchCr > 3) {
                            System.out.println("Entrée invalide.");
                        }

                    } while (searchCr < 1 || searchCr > 3);

                    Document result = null;

                    switch (searchCr) {

                        case 1:
                            System.out.println("Saisissez le titre :");
                            String titreSearch = sc.nextLine().trim();

                            result = mediatheque.rechercherDocument(titreSearch);
                            System.out.println("-----------------------------------------------------------------");

                            break;

                        case 2:
                            int codeSearch = 0;

                            do {
                                System.out.println("Saisissez le code :");

                                if (!sc.hasNextInt()) {
                                    System.out.println("Le code doit être un entier positif.");
                                    sc.nextLine();
                                    continue;
                                }

                                codeSearch = sc.nextInt();
                                sc.nextLine();

                                if (codeSearch <= 0) {
                                    System.out.println("Le code doit être un entier positif.");
                                }

                            } while (codeSearch <= 0);

                            result = mediatheque.rechercherDocument(codeSearch);
                            System.out.println("-----------------------------------------------------------------");

                            break;

                        case 3:
                            System.out.println("Saisissez le titre :");
                            String titre = sc.nextLine().trim();

                            int annee = 0;

                            do {
                                System.out.println("Saisissez l'année de publication :");

                                if (!sc.hasNextInt()) {
                                    System.out.println("Entrée invalide.");
                                    sc.nextLine();
                                    continue;
                                }

                                annee = sc.nextInt();
                                sc.nextLine();

                                if (annee <= 0) {
                                    System.out.println("L'année doit être positive.");
                                }

                            } while (annee <= 0);

                            result = mediatheque.rechercherDocument(titre, annee);


                            break;


                    }

                    // Check the result
                    if (result == null) {
                        System.out.println("Aucun document trouvé.");
                    }
                    else if (searchType.equalsIgnoreCase("a") &&
                            result instanceof Livre) {

                        ((Livre) result).afficherDetails();

                    }
                    else if (searchType.equalsIgnoreCase("b") &&
                            result instanceof Revue) {

                        ((Revue) result).afficherDetails();

                    }
                    else {
                        System.out.println("Le document trouvé ne correspond pas au type choisi.");
                    }
                    System.out.println("-----------------------------------------------------------------");


                    break;



                 case 7:/*Borrow a document*/
                    int CodeBorrow = 0;
                    int IdAdhrBorrow = 0;
                    do {
                        System.out.println("Saisissez le code du document à emprunter :");

                        if (!sc.hasNextInt()) {
                            System.out.println("Le code doit être un entier positif.");
                            sc.nextLine();
                            continue;
                        }

                        CodeBorrow = sc.nextInt();
                        sc.nextLine();

                        if (CodeBorrow <= 0) {
                            System.out.println("Le code doit être un entier positif.");
                        }

                    } while (CodeBorrow <= 0);

                    do {
                        System.out.println("Saisissez l'identifiant de l'adhérent :");

                        if (!sc.hasNextInt()) {
                            System.out.println("L'identifiant doit être un entier positif.");
                            sc.nextLine();
                            continue;
                        }

                        IdAdhrBorrow = sc.nextInt();
                        sc.nextLine();

                        if (IdAdhrBorrow <= 0) {
                            System.out.println("L'identifiant doit être un entier positif.");
                        }

                    } while (IdAdhrBorrow <= 0);

                    Document d = mediatheque.rechercherDocument(CodeBorrow);
                    if (d!=null) {
                        action.executer(d);
                    }
                    mediatheque.borrowDocument(CodeBorrow,IdAdhrBorrow);

                     System.out.println("--------------------Historique--------------------");

                     mediatheque.afficherHistorique(CodeBorrow);

                     System.out.println("---------------------------------------------------");




                     break;
                case 8:/*Return a document*/
                    int CodeReturn = 0;
                    do {
                        System.out.println("Saisissez le code du document à retourner:");

                        if (!sc.hasNextInt()) {
                            System.out.println("Le code doit être un entier positif.");
                            sc.nextLine();
                            continue;
                        }

                        CodeReturn = sc.nextInt();
                        sc.nextLine();

                        if (CodeReturn <= 0) {
                            System.out.println("Le code doit être un entier positif.");
                        }

                    } while (CodeReturn <= 0);
                    Document Return = mediatheque.rechercherDocument(CodeReturn);
                    mediatheque.returnDocument(CodeReturn);

                    System.out.println("--------------------Historique--------------------");

                    mediatheque.afficherHistorique(CodeReturn);

                    System.out.println("---------------------------------------------------");

                    break;
                case 9:/*Display statistics*/
                    new Mediatheque.Statistiques().afficher(mediatheque);
                    System.out.println("-----------------------------------------------------------------");

                    break;


                case 10:/*Exit the application*/
                    System.out.println("Merci d'avoir utilisé notre bibliothèque. Au revoir!");
                    System.out.println("\n");
                    System.out.println("-----------------------------------------------------------------");

                    break;
                default:
                    System.out.println("Entrée invalide.");
            }
        } while ( choice != 10 );

        sc.close();
    }
}
