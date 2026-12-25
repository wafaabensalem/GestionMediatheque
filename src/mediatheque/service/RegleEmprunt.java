package mediatheque.service;

import mediatheque.model.Adherent;
import mediatheque.model.Document;


    public final class RegleEmprunt {
        public boolean peutEmprunter (Document d, Adherent a){
            return d!=null && a !=null && d.estDisponible();
        }
    }
/*
 * Experiment with final classes:
 *
 * The following inheritance is forbidden:
 *
 * class RegleEmpruntSpeciale extends RegleEmprunt {
 * }
 *
 * Java produces a compilation error because RegleEmprunt
 * is declared final.
 *
 * A final class cannot be extended by another class.
 */



