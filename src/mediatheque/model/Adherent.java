package mediatheque.model;

public class Adherent {
    private int id;
    private String nom;
    private String prenom;
    private String email;
    /*constructor*/
    public Adherent(int id,String nom,String prenom,String email){
       this.id=id;
       this.nom=nom;
       this.prenom=prenom;
       this.email=email;
    }
    /*setters and getters*/
    public int getId(){
        return id;
    }
    public void setId(int id){
        if (id > 0){
            this.id=id;
        }
    }
    public String getNom(){
        return nom;
    }
    public void setNom(String nom){
        this.nom=nom;
    }
    public String getPrenom(){
        return prenom;
    }
    public void setPrenom(String prenom){
        this.prenom=prenom;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email=email;
    }
}
