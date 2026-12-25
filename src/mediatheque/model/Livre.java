package mediatheque.model;

public class Livre extends Document{
    private String auteur;
    private int nombrePages;
    /*constructor*/
    public Livre(int code,String titre,int anneePublication,boolean disponible,String auteur,int nombrePages){
        super(code,titre,anneePublication,disponible);
        this.auteur=auteur;
        this.nombrePages=nombrePages;
    }
    /*setters and getters*/
    public String getAuteur(){
        return auteur;
    }
    public void setAuteur(String auteur){
        this.auteur=auteur;
    }
    public int getNombrePages(){
        return nombrePages;
    }
    public void setNombrePages(int nombrePages){
        if (nombrePages > 0){
            this.nombrePages=nombrePages;
        }
    }
    @Override
    public String toString(){
       return super.toString()+
               ", Auteur: "+auteur+
               ", Nombre de pages: "+nombrePages;

    }
    @Override
    public void afficherDetails(){
        System.out.println("=== Details du livre ===");
        System.out.println("Code: "+getCode());
        System.out.println("Titre: "+getTitre());
        System.out.println("Annee de publication: "+getAnneePublication());
        System.out.println("Disponibilite: "+getDisponible());
        System.out.println("Auteur: "+auteur);
        System.out.println("Nombre de pages: "+nombrePages);
    }
}
