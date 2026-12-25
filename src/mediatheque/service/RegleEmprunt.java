package mediatheque.service;

import mediatheque.model.Adherent;
import mediatheque.model.Document;


    public final class RegleEmprunt {
        public boolean peutEmprunter (Document d, Adherent a){
            return d!=null && a !=null && d.estDisponible();
        }
    }



