
package mediatheque.model;

public class Revue extends Document {

    private int numero;
    private String periodicite;

    // Constructor
    public Revue(int code, String titre, int anneePublication,
                 boolean disponible, int numero, String periodicite) {

        super(code, titre, anneePublication, disponible);
        setNumero(numero);
        setPeriodicite(periodicite);

        if (this.numero <= 0 || this.periodicite == null) {
            throw new IllegalArgumentException(
                    "Numéro ou périodicité invalide."
            );
        }
    }

    // Getters and setters
    public void setNumero(int numero) {
        if (numero > 0) {
            this.numero = numero;
        }
    }

    public int getNumero() {
        return numero;
    }

    public void setPeriodicite(String periodicite) {
        if (periodicite != null && !periodicite.trim().isEmpty()) {
            this.periodicite = periodicite;
        }
    }

    public String getPeriodicite() {
        return periodicite;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", Numero de revue: " + numero
                + ", Periodicite: " + periodicite;
    }

    @Override
    public void afficherDetails() {
        System.out.println("=== Details de la revue ===");
        System.out.println("Code: " + getCode());
        System.out.println("Titre: " + getTitre());
        System.out.println("Annee de publication: " + getAnneePublication());
        System.out.println("Disponibilite: " + getDisponible());
        System.out.println("Numero: " + numero);
        System.out.println("Periodicite: " + periodicite);
    }
}
