package  sn.coumba.l2gl.app;

import sn.coumba.l2gl.app.model.Etudiant;
import sn.coumba.l2gl.app.model.Module;
import sn.coumba.l2gl.app.model.Note;
public class Main {

    public static void main(String[] args) {

        // Test override
        Personne p = new Etudiant("Diop", "diop@gmail.com", "2024-001");
        System.out.println("=== TEST OVERRIDE ===");
        System.out.println(p.identite());

        // Test overload
        Etudiant e = new Etudiant("Fall", "fall@gmail.com", "2024-002");
        System.out.println("\n=== TEST OVERLOAD ===");
        System.out.println(e.identite("Etudiant :"));

        // Test interface Affichable
        System.out.println("\n=== TEST AFFICHABLE ===");
        Affichable[] elements = {
                new Etudiant("Ba", "ba@gmail.com", "2024-003"),
                new Module("JAVA101", "Programmation Java"),
                new Etudiant("Sow", "sow@gmail.com", "2024-004"),
                new Module("BD102", "Base de Données")
        };

        for (Affichable a : elements) {
            System.out.println(a.afficher());
        }

        // Test classe Note
        System.out.println("\n=== TEST NOTES ===");
        Etudiant e1 = new Etudiant("Diop", "diop@gmail.com", "2024-001");
        Etudiant e2 = new Etudiant("Fall", "fall@gmail.com", "2024-002");

        Module m1 = new Module("JAVA101", "Programmation Java");
        Module m2 = new Module("BD102", "Base de Données");

        Note n1 = new Note(e1, m1, 8);
        Note n2 = new Note(e1, m2, 13);
        Note n3 = new Note(e2, m1, 17);

        System.out.println(e1.getNom() + " - " + m1.getLibelle() + " : " + n1.getValeur() +
                " | Validée : " + n1.estValidee() + " | Mention : " + n1.mention());

        System.out.println(e1.getNom() + " - " + m2.getLibelle() + " : " + n2.getValeur() +
                " | Validée : " + n2.estValidee() + " | Mention : " + n2.mention());

        System.out.println(e2.getNom() + " - " + m1.getLibelle() + " : " + n3.getValeur() +
                " | Validée : " + n3.estValidee() + " | Mention : " + n3.mention());

        // Test modification note
        System.out.println("\n=== CORRECTION NOTE ===");
        n1.setValeur(11);

        System.out.println(e1.getNom() + " - " + m1.getLibelle() + " : " + n1.getValeur() +
                " | Validée : " + n1.estValidee() + " | Mention : " + n1.mention());
        
        // Test equals et hashCode
        System.out.println("\n=== TEST EQUALS ET HASHCODE ===");

        Etudiant e3 = new Etudiant("Autre Nom", "autre@mail.com", "2024-001");
        System.out.println("Etudiants même matricule equals : " + e1.equals(e3));
        System.out.println("HashCode e1 : " + e1.hashCode());
        System.out.println("HashCode e3 : " + e3.hashCode());

        Module m3 = new Module("JAVA101", "Autre libelle");
        System.out.println("Modules même code equals : " + m1.equals(m3));
        System.out.println("HashCode m1 : " + m1.hashCode());
        System.out.println("HashCode m3 : " + m3.hashCode());

        Note n4 = new Note(e3, m3, 18);
        System.out.println("Notes même identité equals : " + n1.equals(n4));
        System.out.println("HashCode n1 : " + n1.hashCode());
        System.out.println("HashCode n4 : " + n4.hashCode());

        // Test carte officielle
        System.out.println("\n=== TEST CARTE ===");

        Etudiant etu = new Etudiant("Diop", "diop@gmail.com", "2024-010");
        Enseignant ens = new Enseignant("Fall", "fall@universite.sn", "ENS123");

        System.out.println(etu.carte());
        System.out.println();
        System.out.println(ens.carte());

        // Test méthode générique indexOf
        System.out.println("\n=== TEST GENERIC INDEXOF ===");

        Etudiant[] etudiants = {
                new Etudiant("Diop","diop@mail.com","2024-001"),
                new Etudiant("Fall","fall@mail.com","2024-002"),
                new Etudiant("Sow","sow@mail.com","2024-003")
        };

        Etudiant cibleEtudiant = new Etudiant("Test","test@mail.com","2024-002");
        System.out.println("Index Etudiant : " + TableauxUtils.indexOf(etudiants, cibleEtudiant));


        Module[] modules = {
                new Module("JAVA101","Java"),
                new Module("BD102","Base de données"),
                new Module("WEB103","Web")
        };

        Module cibleModule = new Module("BD102","Autre libelle");
        System.out.println("Index Module : " + TableauxUtils.indexOf(modules, cibleModule));


        String[] mots = {"Java","POO","Generics","Test"};
        System.out.println("Index String : " + TableauxUtils.indexOf(mots, "Generics"));

        //Test Registre
        System.out.println("\n=== TEST REGISTRE ===");

        Registre<Etudiant> registreEtudiants = new Registre<>(5);
        Registre<Module> registreModules = new Registre<>(5);

        Etudiant e1 = new Etudiant("Diop","diop@mail.com","2024-001");
        Etudiant e2 = new Etudiant("Fall","fall@mail.com","2024-002");
        Etudiant e3 = new Etudiant("Autre","autre@mail.com","2024-001");

        registreEtudiants.ajouter(e1);
        registreEtudiants.ajouter(e2);

        System.out.println("Taille registre etudiants : " + registreEtudiants.taille());

        try {
        registreEtudiants.ajouter(e3);
        } catch (Exception ex) {
        System.out.println("Erreur doublon étudiant : " + ex.getMessage());
        }

        System.out.println("Recherche 2024-002 : " + registreEtudiants.chercherParId("2024-002"));

        Module m1 = new Module("JAVA101","Java");
        Module m2 = new Module("BD102","Base de données");

        registreModules.ajouter(m1);
        registreModules.ajouter(m2);

        System.out.println("Taille registre modules : " + registreModules.taille());
        System.out.println("Recherche module JAVA101 : " + registreModules.chercherParId("JAVA101"));
    }
}