
package mediatheque.model;

public class Adherent {
    private int id;
    private String nom;
    private String prenom;
    private String email;

    /* Constructor */
    public Adherent(int id, String nom, String prenom, String email) {
        setId(id);
        setNom(nom);
        setPrenom(prenom);
        setEmail(email);
    }

    /* Getters and setters */
    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id > 0) {
            this.id = id;
        }
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        if (nom != null && !nom.trim().isEmpty()) {
            this.nom = nom;
        }
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        if (prenom != null && !prenom.trim().isEmpty()) {
            this.prenom = prenom;
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email != null && !email.trim().isEmpty()
                && email.contains("@") && email.contains(".")) {
            this.email = email;
        }
    }
}
