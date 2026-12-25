
package mediatheque.model;

public class Enseignant extends Adherent {

    private String departement;

    // Constructor
    public Enseignant(int id, String nom, String prenom,
                      String email, String departement) {

        super(id, nom, prenom, email);
        setDepartement(departement);

        if (this.departement == null) {
            throw new IllegalArgumentException(
                    "Le département ne peut pas être vide."
            );
        }
    }

    // Getter and setter
    public void setDepartement(String departement) {
        if (departement != null && !departement.trim().isEmpty()) {
            this.departement = departement;
        }
    }

    public String getDepartement() {
        return departement;
    }
}
