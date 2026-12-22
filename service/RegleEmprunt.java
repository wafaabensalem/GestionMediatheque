package mediatheque.service;

import mediatheque.model.Adherent;
import mediatheque.model.Document;


    public interface RegleEmprunt {
        boolean peutEmprunter (Document d, Adherent a);
    }

