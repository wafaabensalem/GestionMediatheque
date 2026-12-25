package mediatheque.model;

public class Enseignant extends Adherent{
    private String departement;
    /*constructor*/
    public Enseignant(int id,String nom,String prenom,String email,String departement){
        super(id,nom,prenom,email);
        this.departement=departement;
    }
    /*setter and getter*/
    public void setDepartement(String departement){
        this.departement=departement;
    }
    public String getDepartement(){
        return departement;
    }
}
