
package mediatheque.service;

import mediatheque.model.*;

public class Mediatheque {

    public static final int DUREE_MAX_EMPRUNT = 15;

    private static String nomMediatheque;

    private Document[] documents = new Document[100];
    private Adherent[] adherents = new Adherent[100];

    private int counterDocs = 0;
    private int nbAdherents = 0;

    // Constructor
    public Mediatheque(String nom) {
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Le nom de la médiathèque ne peut pas être vide."
            );
        }

        nomMediatheque = nom;
    }

    // Static getters
    public static String getNomMediatheque() {
        return nomMediatheque;
    }

    // Returns the total number of Document objects created.
    public static int getNbDocuments() {
        return Document.getNbDocuments();
    }

    // Add a document
    public void addDocument(Document d) {

        if (d == null) {
            System.out.println("Document invalide.");
            return;
        }

        for (int i = 0; i < counterDocs; i++) {
            if (documents[i].equals(d)) {
                System.out.println("Document existe déjà.");
                return;
            }
        }

        if (counterDocs < documents.length) {
            documents[counterDocs] = d;
            counterDocs++;

            System.out.println("Document ajouté avec succès.");
        } else {
            System.out.println(
                    "Impossible d'ajouter le document, la médiathèque est pleine."
            );
        }
    }

    // Add an adherent
    public void addAdherent(Adherent a) {

        if (a == null) {
            System.out.println("Adhérent invalide.");
            return;
        }

        for (int i = 0; i < nbAdherents; i++) {
            if (adherents[i].getId() == a.getId()) {
                System.out.println("Cet adhérent existe déjà.");
                return;
            }
        }

        if (nbAdherents < adherents.length) {
            adherents[nbAdherents] = a;
            nbAdherents++;

            System.out.println("Adhérent ajouté avec succès.");
        } else {
            System.out.println("La liste des adhérents est pleine.");
        }
    }

    // Display all documents
    public void displayDocuments() {

        if (counterDocs == 0) {
            System.out.println("Aucun document dans la médiathèque.");
            return;
        }

        for (int i = 0; i < counterDocs; i++) {
            documents[i].afficherDetails();
        }
    }

    // Display all adherents
    public void displayAdherent() {

        if (nbAdherents == 0) {
            System.out.println("Aucun adhérent dans la médiathèque.");
            return;
        }

        for (int i = 0; i < nbAdherents; i++) {
            System.out.println(
                    adherents[i].getId() + " "
                            + adherents[i].getNom() + " "
                            + adherents[i].getPrenom() + " "
                            + adherents[i].getEmail()
            );
        }
    }

    // Search a document by title
    public Document rechercherDocument(String titre) {

        if (titre == null) {
            return null;
        }

        for (int i = 0; i < counterDocs; i++) {
            if (documents[i].getTitre().equalsIgnoreCase(titre)) {
                return documents[i];
            }
        }

        return null;
    }

    // Search a document by code
    public Document rechercherDocument(int code) {

        for (int i = 0; i < counterDocs; i++) {
            if (documents[i].getCode() == code) {
                return documents[i];
            }
        }

        return null;
    }

    // Search a document by title and publication year
    public Document rechercherDocument(String titre, int annee) {

        if (titre == null) {
            return null;
        }

        for (int i = 0; i < counterDocs; i++) {
            if (documents[i].getTitre().equalsIgnoreCase(titre)
                    && documents[i].getAnneePublication() == annee) {
                return documents[i];
            }
        }

        return null;
    }

    // Search an adherent by ID
    public Adherent searchAdherent(int id) {

        for (int i = 0; i < nbAdherents; i++) {
            if (adherents[i].getId() == id) {
                return adherents[i];
            }
        }

        return null;
    }

    // Check whether a document exists
    public boolean documentExiste(int code) {
        return rechercherDocument(code) != null;
    }

    // Check document availability using a local class
    public boolean verifierDisponibilite(int code) {

        Document d = rechercherDocument(code);

        // Local class: accessible only inside this method.
        // d is effectively final because it is not modified.
        class Verification {

            boolean verifier() {
                return d != null && d.estDisponible();
            }
        }

        return new Verification().verifier();
    }

    // Borrow a document
    public void borrowDocument(int code, int idAdherent) {

        Adherent a = searchAdherent(idAdherent);

        if (!documentExiste(code)) {
            System.out.println("Document introuvable.");
            return;
        }

        if (a == null) {
            System.out.println("Adhérent introuvable.");
            return;
        }

        if (!verifierDisponibilite(code)) {
            System.out.println("Document non disponible.");
            return;
        }

        Document d = rechercherDocument(code);

        RegleEmprunt regle = new RegleEmprunt();

        if (regle.peutEmprunter(d, a)) {

            // Using the Empruntable interface reference.
            Empruntable e = d;
            e.emprunter();

            System.out.println(
                    "Durée maximale : " + DUREE_MAX_EMPRUNT + " jours."
            );
        }
    }

    // Return a document
    public void returnDocument(int code) {

        Document d = rechercherDocument(code);

        if (d == null) {
            System.out.println("Document introuvable.");
            return;
        }

        d.retourner();
    }

    // Display the history of a document
    // Uses the non-static inner class Document.Historique.
    public void afficherHistorique(int code) {

        Document d = rechercherDocument(code);

        if (d == null) {
            System.out.println("Document introuvable.");
            return;
        }

        d.getHistorique().afficherHistorique();
    }

    // Apply an action to all documents
    public void applyAction(ActionDocument action) {

        if (action == null) {
            return;
        }

        for (int i = 0; i < counterDocs; i++) {
            action.executer(documents[i]);
        }
    }

    // Static nested class
    public static class Statistiques {

        public void afficher(Mediatheque m) {

            if (m == null) {
                System.out.println("Médiathèque invalide.");
                return;
            }

            System.out.println(
                    "Médiathèque : " + getNomMediatheque()
            );

            System.out.println(
                    "Nombre de documents : " + m.counterDocs
            );

            System.out.println(
                    "Nombre d'adhérents : " + m.nbAdherents
            );

            int livres = 0;
            int revues = 0;
            int etudiants = 0;
            int enseignants = 0;

            // Count books and journals
            for (int i = 0; i < m.counterDocs; i++) {

                if (m.documents[i] instanceof Livre) {
                    livres++;
                } else if (m.documents[i] instanceof Revue) {
                    revues++;
                }
            }

            // Count students and teachers
            for (int i = 0; i < m.nbAdherents; i++) {

                if (m.adherents[i] instanceof Etudiant) {
                    etudiants++;
                } else if (m.adherents[i] instanceof Enseignant) {
                    enseignants++;
                }
            }

            System.out.println("Livres : " + livres);
            System.out.println("Revues : " + revues);
            System.out.println("Étudiants : " + etudiants);
            System.out.println("Enseignants : " + enseignants);

            int dispo = 0;

            for (int i = 0; i < m.counterDocs; i++) {
                if (m.documents[i].estDisponible()) {
                    dispo++;
                }
            }

            System.out.println("Documents disponibles : " + dispo);
            System.out.println(
                    "Documents empruntés : " + (m.counterDocs - dispo)
            );
        }
    }
}
