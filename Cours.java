package ecole;

import java.util.ArrayList;

public class Cours {
    private String intitule;
    private Enseignant responsable;
    private ArrayList<Etudiant> etudiants = new ArrayList<>();

    public Cours(String intitule, Enseignant responsable) {
        this.intitule = intitule;
        this.responsable = responsable;
    }

    public void inscrire(Etudiant e) {
        etudiants.add(e);
    }

    public Etudiant getMeilleurEtudiant() {
        Etudiant meilleur = null;
        for (Etudiant e : etudiants) {
            if (meilleur == null || e.calculerMoyenne() > meilleur.calculerMoyenne()) {
                meilleur = e;
            }
        }
        return meilleur;
    }

    public void afficherMeilleurEtudiant() {
        Etudiant m = getMeilleurEtudiant();
        if (m == null) {
            System.out.println("Aucun étudiant inscrit au cours " + intitule);
        } else {
            System.out.println("Cours : " + intitule + " (responsable : " + responsable.getNom() + ")");
            System.out.println("Meilleur étudiant : " + m.getPrenom() + " " + m.getNom()
                    + " avec une moyenne de " + String.format("%.2f", m.calculerMoyenne()));
        }
    }
}