
package mediatheque.model;

import java.util.ArrayList;

public abstract class Document implements Empruntable {

    private static int nbDocuments = 0;

    private final int code;
    private String titre;
    private int anneePublication;
    private boolean disponible;

    private final Historique historique = new Historique();

    // Constructor: a new document is available by default.
    public Document(int code, String titre, int anneePublication) {
        this(code, titre, anneePublication, true);
    }

    // Constructor with an explicit availability value.
    public Document(int code, String titre, int anneePublication,
                    boolean disponible) {

        if (code <= 0) {
            throw new IllegalArgumentException("Le code doit être positif.");
        }

        if (titre == null || titre.trim().isEmpty()) {
            throw new IllegalArgumentException("Le titre ne peut pas être vide.");
        }

        if (anneePublication < 0) {
            throw new IllegalArgumentException("L'année ne peut pas être négative.");
        }

        this.code = code;
        this.titre = titre;
        this.anneePublication = anneePublication;
        this.disponible = disponible;

        nbDocuments++;
        historique.ajouterOperation("Création du document.");
    }

    // Static methods
    public static int getNbDocuments() {
        return nbDocuments;
    }

    public static void afficherNombreDocuments() {
        System.out.println("Nombre total de documents créés : " + nbDocuments);
    }

    // Getters and setters
    public int getCode() {
        return code;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        if (titre != null && !titre.trim().isEmpty()) {
            this.titre = titre;
        }
    }

    public int getAnneePublication() {
        return anneePublication;
    }

    public void setAnneePublication(int anneePublication) {
        if (anneePublication >= 0) {
            this.anneePublication = anneePublication;
        }
    }

    public boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    // Final method: subclasses cannot override it.
    public final void afficherCode() {
        System.out.println("Code du document : " + code);
    }

    /*
     * Experiment with final methods:
     *
     * If a subclass tries to override afficherCode(), Java produces
     * a compilation error because the method is declared final.
     *
     * Example of an invalid override:
     *
     * @Override
     * public void afficherCode() {
     *     System.out.println("Nouveau code");
     * }
     */

    // Access to the history belonging to this document.
    public Historique getHistorique() {
        return historique;
    }

    // Non-static inner class
    public class Historique {

        private final ArrayList<String> operations = new ArrayList<>();

        private void ajouterOperation(String operation) {
            operations.add(operation);
        }

        public void afficherHistorique() {
            System.out.println("Historique du document : " + titre);
            System.out.println("Code : " + code);

            if (operations.isEmpty()) {
                System.out.println("Aucune opération enregistrée.");
            } else {
                for (String operation : operations) {
                    System.out.println("- " + operation);
                }
            }
        }
    }

    @Override
    public String toString() {
        return "Code: " + code
                + ", Titre: " + titre
                + ", Annee de publication: " + anneePublication
                + ", Disponible: " + disponible;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Document)) {
            return false;
        }

        Document d = (Document) obj;
        return code == d.code;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(code);
    }

    public abstract void afficherDetails();

    @Override
    public void emprunter() {
        if (disponible) {
            disponible = false;
            historique.ajouterOperation("Document emprunté.");
            System.out.println("Emprunt effectué avec succès.");
        } else {
            System.out.println("Le document est déjà indisponible.");
        }
    }

    @Override
    public void retourner() {
        if (!disponible) {
            disponible = true;
            historique.ajouterOperation("Document retourné.");
            System.out.println("Document retourné avec succès.");
        } else {
            System.out.println("Le document est déjà disponible.");
        }
    }

    @Override
    public boolean estDisponible() {
        return disponible;
    }
}
