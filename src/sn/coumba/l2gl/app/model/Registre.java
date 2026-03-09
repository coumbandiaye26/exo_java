package sn.coumba.l2gl.app.model;

public class Registre<T extends Identifiable> {

    private final T[] elements;
    private int taille;

    public Registre(int capacite) {

        if (capacite <= 0) {
            throw new IllegalArgumentException("Capacité invalide");
        }
        // Java ne permet pas de créer directement un tableau générique.
        // On crée donc un tableau d'Object puis on fait un cast contrôlé.
        this.elements = (T[]) new Identifiable[capacite];
        this.taille = 0;
    }
    public void ajouter(T e) {
        if (e == null) {
            throw new IllegalArgumentException("Element null interdit");
        }
        for (int i = 0; i < taille; i++) {
            if (elements[i].identifiant().equals(e.identifiant())) {
                throw new IllegalArgumentException("Doublon d'identité : " + e.identifiant());
            }
        }
        if (taille >= elements.length) {
            throw new IllegalStateException("Registre plein");
        }

        elements[taille] = e;
        taille++;
    }
    public T chercherParId(String id) {

        if (id == null) {
            return null;
        }

        for (int i = 0; i < taille; i++) {
            if (elements[i].identifiant().equals(id)) {
                return elements[i];
            }
        }
        return null;
    }
    public int taille() {
        return taille;
    }
}