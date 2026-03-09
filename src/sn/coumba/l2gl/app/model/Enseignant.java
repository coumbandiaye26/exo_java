package  sn.coumba.l2gl.app.model;

public class Enseignant extends Personne {

    private final String numeroSomme;

    public Enseignant(String nom, String email, String numeroSomme) {
        super(nom, email);

        if (numeroSomme == null || numeroSomme.trim().isEmpty()) {
            throw new IllegalArgumentException("Le numéro de somme ne doit pas être vide.");
        }

        this.numeroSomme = numeroSomme;
    }

    public String getNumeroSomme() {
        return numeroSomme;
    }

    @Override
    public String role() {
        return "Enseignant";
    }
    @Override
    public String identite() {
        return getNom() + " (" + numeroSomme + ")";
    }
}