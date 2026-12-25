package mediatheque.model;

public abstract class Document implements Empruntable{
    private final int code;
    private String titre;
    private int anneePublication;
    private boolean disponible;
    /*constructor*/
    public Document(int code,String titre,int anneePublication,boolean disponible){
        this.code=code;
        this.titre=titre;
        this.anneePublication=anneePublication;
        this.disponible=disponible;
    }
    /*getters and setters*/
    public int getCode(){

        return code;
    }
    public String getTitre(){
        return titre;
    }
    public void setTitre(String titre){
        this.titre=titre;
    }
    public int getAnneePublication(){
        return anneePublication;
    }
    public void setAnneePublication(int anneePublication){
        if (anneePublication>=0){
            this.anneePublication=anneePublication;
        }

    }
    public boolean getDisponible(){
        return disponible;
    }
    public void setDisponible(boolean disponible){
        this.disponible=disponible;
    }
    /*Override the toString()*/
    @Override
    public String toString(){
        return "Code: "+code+
                ", Titre: "+titre+
                ", Annee de publication: "+anneePublication+
                ", Disponible: "+disponible;
    }
    /*Override equals(): we only compare code because it is unique for each document*/
    @Override
    public boolean equals(Object obj){
        if (!(obj instanceof Document)){
            return false;
        }
        /*casting*/
        Document d=(Document) obj;
        return this.code==d.code;
    }
    /*abstract method afficherDetails()*/
    public abstract void afficherDetails();
    /*implimentation of Empruntable*/
    @Override
    public void emprunter(){
        if (getDisponible()){
            setDisponible(false);
            System.out.println("Emprunt effectue avec succes.");
        }
        else{
            System.out.println("Le document est deja indisponible.");
        }
    }
    @Override
    public void retourner(){
        if (!getDisponible()){
            setDisponible(true);
            System.out.println("Document retourne avec succes.");
        }
        else {
            System.out.println("Le document est deja disponible.");
        }
    }
    @Override
    public boolean estDisponible(){
        return getDisponible();
    }
}
