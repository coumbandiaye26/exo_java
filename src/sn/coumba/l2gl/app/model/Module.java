package sn.coumba.l2gl.app.model;

//identité de Module = code uniquement

public class Module implements Affichable,Identifiable {

    private final String code;
    private final String libelle;

    public Module(String code, String libelle) {

        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Code du module invalide");
        }

        if (libelle == null || libelle.trim().isEmpty()) {
            throw new IllegalArgumentException("Libelle du module invalide");
        }

        this.code = code;
        this.libelle = libelle;
    }

    public String getCode() {
        return code;
    }

    public String getLibelle() {
        return libelle;
    }

    @Override
    public String afficher() {
        return "Module : " + code + " - " + libelle;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Module)) return false;
        Module module = (Module) o;
        return Objects.equals(code, module.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    
    @Override
    public String identifiant() {
        return code;
    }
    
    }
}