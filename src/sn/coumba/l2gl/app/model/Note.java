package  sn.coumba.l2gl.app.model;

//identité de Note = couple (etudiant.matricule, module.code)
public class Note {

    private final Etudiant etudiant;
    private final Module module;
    private double valeur;

    public Note(Etudiant etudiant, Module module, double valeur) {

        if (etudiant == null) {
            throw new IllegalArgumentException("L'etudiant ne peut pas être null");
        }
        if (module == null) {
            throw new IllegalArgumentException("Le module ne peut pas être null");
        }
        if (valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("La note doit être comprise entre 0 et 20");
        }

        this.etudiant = etudiant;
        this.module = module;
        this.valeur = valeur;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public Module getModule() {
        return module;
    }

    public double getValeur() {
        return valeur;
    }

    public void setValeur(double valeur) {
        if (valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("La note doit être comprise entre 0 et 20");
        }
        this.valeur = valeur;
    }

    public boolean estValidee() {
        return valeur >= 10;
    }

    public String mention() {

        if (valeur < 10) {
            return "Ajourné";
        } else if (valeur < 12) {
            return "Passable";
        } else if (valeur < 14) {
            return "Assez bien";
        } else if (valeur < 16) {
            return "Bien";
        } else {
            return "Très bien";
        }
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Note)) return false;
        Note note = (Note) o;
        return Objects.equals(etudiant.getMatricule(), note.etudiant.getMatricule()) &&
               Objects.equals(module.getCode(), note.module.getCode());
    }

    @Override
    public int hashCode() {
        return Objects.hash(etudiant.getMatricule(), module.getCode());
    }
}