package ecole;

public class Etudiant extends personne {
    private String matricule;
    private double[] notes = new double[20]; // capacité maximale
    private int nbNotes = 0;

    public Etudiant(String nom, String prenom, String email, String matricule) {
        super(nom, prenom, email);
        this.matricule = matricule;
    }

    public String getMatricule() { return matricule; }

    public void ajouterNote(double note) {
        if (nbNotes < notes.length) {
            notes[nbNotes++] = note;
        } else {
            System.out.println("Tableau de notes plein !");
        }
    }

    public double calculerMoyenne() {
        if (nbNotes == 0) return 0;
        double somme = 0;
        for (int i = 0; i < nbNotes; i++) {
            somme += notes[i];
        }
        return somme / nbNotes;
    }

    @Override
    public String getRole() { return "Etudiant"; }

    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Matricule : " + matricule);
        System.out.println("Moyenne   : " + String.format("%.2f", calculerMoyenne()));
    }
}