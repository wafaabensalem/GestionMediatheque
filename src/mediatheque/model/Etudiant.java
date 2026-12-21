package mediatheque.model;

public class Etudiant extends Adherent{
    private String matricule;
    private String specialite;
    /*constructor*/
    public Etudiant(int id,String nom,String prenom,String email,String matricule,String specialite){
        super(id, nom,prenom,email);
        this.matricule=matricule;
        this.specialite=specialite;
    }
    /*setters and getters*/
    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }
    public String getMatricule(){
        return matricule;
    }
    public void setSpecialite(String specialite){
        this.specialite=specialite;
    }
    public String getSpecialite(){
        return specialite;
    }
}
