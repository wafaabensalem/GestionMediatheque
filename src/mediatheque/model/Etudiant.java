
package mediatheque.model;

public class Etudiant extends Adherent {
    private String matricule;
    private String specialite;

    /* Constructor */
    public Etudiant(int id, String nom, String prenom, String email,
                    String matricule, String specialite) {
        super(id, nom, prenom, email);
        setMatricule(matricule);
        setSpecialite(specialite);
    }

    /* Setters and getters */
    public void setMatricule(String matricule) {
        if (matricule != null && !matricule.trim().isEmpty()) {
            this.matricule = matricule;
        }
    }

    public String getMatricule() {
        return matricule;
    }

    public void setSpecialite(String specialite) {
        if (specialite != null && !specialite.trim().isEmpty()) {
            this.specialite = specialite;
        }
    }

    public String getSpecialite() {
        return specialite;
    }
}
