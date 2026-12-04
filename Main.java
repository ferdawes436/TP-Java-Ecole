package ecole;

public class Main {
    public static void main(String[] args) {
        Etudiant e1 = new Etudiant("Ben Ali", "Sami", "sami.benali@ecole.tn", "E001");
        e1.ajouterNote(14);
        e1.ajouterNote(16.5);
        e1.ajouterNote(12);

        Etudiant e2 = new Etudiant("Trabelsi", "Lina", "lina.trabelsi@ecole.tn", "E002");
        e2.ajouterNote(18);
        e2.ajouterNote(15);

        Enseignant p1 = new Enseignant("Gharbi", "Karim", "karim.gharbi@ecole.tn", "Java", 120);
        Enseignant p2 = new Enseignant("Mansour", "Salma", "salma.mansour@ecole.tn", "Bases de données", 90);

        // Polymorphisme : type déclaré personne, objets de types différents
        personne[] personnes = { e1, e2, p1, p2 };

        for (personne p : personnes) {
            p.afficherInfos();
            System.out.println("------------------------------");
        }
        Cours cours = new Cours("Programmation Java", p1);
        cours.inscrire(e1);
        cours.inscrire(e2);
        cours.afficherMeilleurEtudiant();
    }
}