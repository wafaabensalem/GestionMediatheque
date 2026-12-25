
package mediatheque.model;

public class Livre extends Document {

    private String auteur;
    private int nombrePages;

    // Constructor
    public Livre(int code, String titre, int anneePublication,
                 boolean disponible, String auteur, int nombrePages) {

        super(code, titre, anneePublication, disponible);
        setAuteur(auteur);
        setNombrePages(nombrePages);

        if (this.auteur == null || this.nombrePages <= 0) {
            throw new IllegalArgumentException(
                    "Auteur ou nombre de pages invalide."
            );
        }
    }

    // Getters and setters
    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        if (auteur != null && !auteur.trim().isEmpty()) {
            this.auteur = auteur;
        }
    }

    public int getNombrePages() {
        return nombrePages;
    }

    public void setNombrePages(int nombrePages) {
        if (nombrePages > 0) {
            this.nombrePages = nombrePages;
        }
    }

    @Override
    public String toString() {
        return super.toString()
                + ", Auteur: " + auteur
                + ", Nombre de pages: " + nombrePages;
    }

    @Override
    public void afficherDetails() {
        System.out.println("=== Details du livre ===");
        System.out.println("Code: " + getCode());
        System.out.println("Titre: " + getTitre());
        System.out.println("Annee de publication: " + getAnneePublication());
        System.out.println("Disponibilite: " + getDisponible());
        System.out.println("Auteur: " + auteur);
        System.out.println("Nombre de pages: " + nombrePages);
    }
}
