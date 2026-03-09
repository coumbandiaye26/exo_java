package sn.coumba.l2gl.app.model;

import java.util.Objects;
//identité de Etudiant = matricule uniquement.
//Le matricule est final et ne peut pas être modifié après la construction.

public final class Etudiant extends Personne implements Affichable,Identifiable {

    private final String matricule;

    public Etudiant(String nom, String email, String matricule) {
        super(nom, email);

        if (matricule == null || matricule.trim().isEmpty()) {
            throw new IllegalArgumentException("Le matricule ne doit pas être vide.");
        }

        if (!matricule.matches("\\d{4}-\\d{3}")) {
            throw new IllegalArgumentException("Le matricule doit être au format YYYY-NNN (ex: 2024-001).");
        }

        this.matricule = matricule;
    }
    public String getMatricule() {
        return matricule;
    }
     
    @Override
    public String identite() {
        return getNom() + " (" + matricule + ")";
    }
    
    // OVERLOAD 
    public String identite(String prefixe) {
        return prefixe + " " + identite();
    }
    @Override
    public String role() {
        return "Etudiant";
    }
    
     @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Etudiant)) return false;
        Etudiant etudiant = (Etudiant) o;
        return Objects.equals(matricule, etudiant.matricule);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(matricule);
    }
    @Override
    public String identifiant() {
        return matricule;
    }
}