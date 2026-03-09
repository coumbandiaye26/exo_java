package  sn.coumba.l2gl.app.model;

public abstract class Personne {

    private final String nom;
    private final String email;

    public Personne(String nom, String email) {

        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom ne doit pas être null ou vide.");
        }

        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("L'email ne doit pas être null ou vide.");
        }

        if (!email.contains("@")) {
            throw new IllegalArgumentException("Email invalide : il doit contenir '@'.");
        }

        this.nom = nom;
        this.email = email;
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }
     public String identite() {
        return "Nom : " + nom + " | Email : " + email;
    }
    public abstract String role();
    
    // Méthode finale avec format officiel
    public final String carte() {
        return "ROLE: " + role() + "\n" +
               "IDENTITE: " + identite() + "\n" +
               "CONTACT: " + getEmail();
    }
}