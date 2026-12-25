package mediatheque.service;
import mediatheque.model.*;


public class Mediatheque {
    public static final int DUREE_MAX_EMPRUNT = 15;
    private static String nomMediatheque;
    private static int nbDocuments =0;
    private Document[] documents = new Document[100];
    private Adherent[] adherents = new Adherent [100];
    private int counterDocs = 0;
    private int nbAdherents = 0;
    private String[] historique= new String [100];

    public Mediatheque(String nom){
        nomMediatheque = nom;
    }
    public static String getNomMediatheque(){
        return nomMediatheque;
    }

    public static  int getNbDocuments(){
        return nbDocuments;
    }
    public void addDocument (Document d) {
        if (d == null) {
            System.out.println("Document invalide");
            // no documents added
            return;
        }
        for (int i = 0; i < counterDocs; i++) {
            if (documents[i].equals(d)) {
                System.out.println("Document existe déjà");
                return;

            }
        }
        if (counterDocs < 100) {
            documents[counterDocs] = d;
            historique[counterDocs]="Création du document (code:"+d.getCode()+")\n";
            counterDocs++;
            nbDocuments++;
            System.out.println("Document ajouté avec succès");

        } else {
            System.out.println("Impossible d'ajouter le document, la médiathèque est pleine");
        }
    }
    public void addAdherent (Adherent a){
            if (a == null) {
                System.out.println("Adhérent invalide");
                return;
            }
            for (int i = 0; i < nbAdherents; i++) {
                if (adherents[i].getId() == a.getId()) {
                    System.out.println("Cet adhérent existe déjà");
                    return;
                }
            }
            if (nbAdherents < 100) {
                adherents[nbAdherents] = a;
                nbAdherents++;
                System.out.println("Adhérent ajouté avec succès");
            }
            else {
                System.out.println("La liste des adhérents est pleine");
            }


    }
    public void displayDocuments(){
        for (int i = 0; i < counterDocs; i++) {
            documents[i].afficherDetails();
        }
    }
    public void displayAdherent(){
        for (int i = 0; i < nbAdherents; i++) {
            System.out.println(adherents[i].getId()+" "+
                    adherents[i].getNom()+" "+adherents[i].getPrenom()
                    +" "+adherents[i].getEmail());
        }
    }
    public Document rechercherDocument (String titre){
        for (int i = 0; i < counterDocs; i++) {
            if (documents[i].getTitre().equalsIgnoreCase(titre)){
                return documents[i];
            }

        }
        return null;
    }
    //Overloading with same name different parameters
    // we return null if we don't find it so we have to check before using it
    public Document rechercherDocument (int code){
        for (int i = 0; i < counterDocs; i++) {
            if (documents[i].getCode()== code){
                return documents[i];
            }

        }
        return null;
    }

    public Document rechercherDocument (String titre, int année){
        for (int i = 0; i < counterDocs; i++) {
            if (documents[i].getTitre().equalsIgnoreCase(titre) &&
            documents[i].getAnneePublication() == année){
                return documents[i];
            }

        }
        return null;
    }
public Adherent searchAdherent (int id){
  for (int i = 0; i < nbAdherents; i++) {
      if (adherents[i].getId() == id){
        return adherents[i];
      }
  }
  return null;
}
    public boolean documentExiste (int code){
        return rechercherDocument(code) !=null;
    }
    public boolean verifierDisponibilite (int code){
        Document d = rechercherDocument(code);
        //local class so we can only use it inside this method
        // d is never changed so we can use it here
        class Verification{
            boolean verifier(){
                return d !=null && d.estDisponible();
            }
        }
        return new  Verification().verifier();
    }

    public void borrowDocument (int code , int idAdherent) {
        Adherent a= searchAdherent(idAdherent);
        if (!documentExiste(code)){
            System.out.println("Document introuvable");
        } else if (a== null) {
            System.out.println("Adhérent introuvable");
        } else if (!verifierDisponibilite(code)) {
            System.out.println("Document non disponible");
        }
        else {
            Document d =rechercherDocument(code);
            RegleEmprunt regle = new RegleEmprunt() ;
            if (regle.peutEmprunter(d,a)){
                Empruntable e=d;
                e.emprunter();
                for (int i = 0; i < counterDocs; i++) {
                    if (documents[i].getCode()==code){
                        historique[i]+="Emprunté par "+a.getPrenom()+" "+a.getNom()
                                +" (id "+a.getId()+") pour "+DUREE_MAX_EMPRUNT+ " jour(s)\n";
                    }
                }
                System.out.println("Durée max :"+ DUREE_MAX_EMPRUNT+" jours");
            }
        }
    }
    public void returnDocument (int code){
        Document e =rechercherDocument(code);
        if(e == null){
            System.out.println("Document introuvable");
        }
        else {
              if (!e.estDisponible()) {
                  for (int i = 0; i < counterDocs; i++) {
                      if (documents[i].getCode() == code) {
                          historique[i] += "Retourné à la médiathèque\n";
                      }
                  }


            }
            e.retourner();
        }

    }
    // inner class can use the private attributes of mediathique
    public class Historique {
        public void afficherHistorique (int code){
            for (int i = 0; i < counterDocs; i++) {
                if (documents[i].getCode()==code){
                    System.out.println("Historique du document -"+code+"- "
                            +documents[i].getTitre()+":");
                    System.out.println(historique[i]);
                    return;

                }
            }
            System.out.println("Document introuvable");
        }
    }
    public void afficherHistorique (int code){
        Historique h= new Historique();
        h.afficherHistorique(code); // prints the history of this document
    }
    public void applyAction (ActionDocument action){
        if (action == null){
            return ;
        }
        for (int i = 0; i < counterDocs; i++) {
            action.executer(documents[i]);
        }
    }
    // static class so we don't need a Mediatheque object to create it (a non static inner class would need one)
    public static class Statistiques {
      public void afficher (Mediatheque m){
          System.out.println("Médiathèque: "+getNomMediatheque());
          System.out.println("Nombre de documents: "+ m.counterDocs);
          System.out.println("Nombre d'adhérents: "+ m.nbAdherents);
          int livres = 0;
          int revues = 0;
          int etudiants = 0;
          int enseignants = 0;
          for (int i = 0; i < m.counterDocs; i++) {
              if (m.documents[i] instanceof Livre){
                  livres ++;
              }
              else if (m.documents[i] instanceof Revue){
                  revues ++;
              }
          }
          for (int i = 0; i < m.nbAdherents; i++) {
              if (m.adherents[i] instanceof Etudiant) {
                  etudiants ++;
              }
              else if (m.adherents[i] instanceof Enseignant) {
                  enseignants++;
              }
          }
          System.out.println("Livres: "+ livres);
          System.out.println("Revues: "+ revues);
          System.out.println("Etudiants: "+etudiants);
          System.out.println("Enseignants: "+enseignants);
          int dispo = 0;
          for (int i = 0; i < m.counterDocs; i++) {
              if(m.documents[i].estDisponible()) {
                  dispo ++;
              }
          }
          System.out.println("Documents disponibles: "+dispo);
          System.out.println("Documents empruntés: "+(m.counterDocs -dispo));
      }
    }
}
