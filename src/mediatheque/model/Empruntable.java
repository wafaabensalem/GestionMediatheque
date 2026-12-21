package mediatheque.model;

public interface Empruntable {
    void emprunter();
    void retourner();
    boolean estDisponible();
}
