package mediatheque.service;
import mediatheque.model.*;


public class Mediatheque {
    public static final int MAX_EMPRUNT = 15;
    private String nameMediatique;
    private static int nbDocuments =0;
    private Document[] documents = new Document[100];
    private Adherent[] adherents = new Adherent [100];
    private int counterDocs = 0;
    private int nbAdherents = 0;

    public Mediatheque(String nameMediatique){
        this.nameMediatique = nameMediatique;
    }
    public String getNameMediatique(){
        return nameMediatique;
    }
    public static  int getNbDocuments(){
        return nbDocuments;
    }
    public void addDocument (Document d) {
        if (d == null) {
            System.out.println("Document invalid");
            // no documents added
            return;
        }
        for (int i = 0; i < counterDocs; i++) {
            if (documents[i].equals(d)) {
                System.out.println("Document already exists");
                return;

            }
        }
        if (counterDocs < 100) {
            documents[counterDocs] = d;
            counterDocs++;
            nbDocuments++;
            System.out.println("Document added succesfully");

        } else {
            System.out.println("Cannot add the document the library is full");
        }
    }
    public void addAdherent (Adherent a){
            if (a == null) {
                System.out.println("Adherent invalid");
                return;
            }
            for (int i = 0; i < nbAdherents; i++) {
                if (adherents[i].getId() == a.getId()) {
                    System.out.println("Adherent already exists");
                    return;
                }
            }
            if (nbAdherents < 100) {
                adherents[nbAdherents] = a;
                nbAdherents++;
                System.out.println("Adherent added succesfully");
            }
            else {
                System.out.println("The Adherent list is full");
            }


    }
    public void displayDocuments(){
        for (int i = 0; i < counterDocs; i++) {
            System.out.println(documents[i]);
        }
    }
    public void displayAdherent(){
        for (int i = 0; i < nbAdherents; i++) {
            System.out.println(adherents[i].getId()+" "+
                    adherents[i].getNom()+" "+adherents[i].getPrenom()
                    +" "+adherents[i].getEmail());
        }
    }
    public Document searchDocument (String titre){
        for (int i = 0; i < counterDocs; i++) {
            if (documents[i].getTitre().equalsIgnoreCase(titre)){
                return documents[i];
            }

        }
        return null;
    }
    public Document searchDocument (int code){
        for (int i = 0; i < counterDocs; i++) {
            if (documents[i].getCode()== code){
                return documents[i];
            }

        }
        return null;
    }
    public Document searchDocument (String titre, int année){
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

    public void borrowDocument (int code , int idAdherent) {
        class Verification implements RegleEmprunt {
            @Override
            public boolean peutEmprunter(Document d, Adherent a) {
                return d !=null && a !=null && d.estDisponible();
            }
        }
        Document d= searchDocument(code);
        Adherent a= searchAdherent(idAdherent);
        if (d == null){
            System.out.println("Document not found");
        }
        else if (a ==null){
            System.out.println("Adherent not found");
        }
        else {
            Verification verif =new Verification();
            if (verif.peutEmprunter(d,a)){
                d.emprunter();
                System.out.println("Max duration: "+ MAX_EMPRUNT +" days");
            }
            else{
                System.out.println("Document not available");
            }
        }
    }
    public void returnDocument (int code){
        Document d =searchDocument(code);
        if(d == null){
            System.out.println("Document not found");
        }
        else {
            d.retourner();
        }
    }
    public void applyAction (ActionDocument action){
        if (action == null){
            return ;
        }
        for (int i = 0; i < counterDocs; i++) {
            action.executer(documents[i]);
        }
    }
    public static class Statistiques {
      public static void afficher (Mediatheque m){
          System.out.println("Mediatheque: "+ m.getNameMediatique());
          System.out.println("Number of documents "+ m.counterDocs);
          System.out.println("Number of adherents "+ m.nbAdherents);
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
          System.out.println("Books :"+ livres);
          System.out.println("Journals "+ revues);
          System.out.println("Students "+etudiants);
          System.out.println("Teachers "+enseignants);
          int dispo = 0;
          for (int i = 0; i < m.counterDocs; i++) {
              if(m.documents[i].estDisponible()) {
                  dispo ++;
              }
          }
          System.out.println("Available documents : "+dispo);
          System.out.println("Borrowed documents "+(m.counterDocs -dispo));
      }
    }
}
