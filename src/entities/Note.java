package entities;

public class Note {
    private Etudiant etudiant;
    private Cours cours;
    private double valeur;


    public Note ( Etudiant etudiant , Cours cours , double valeur){
        this.etudiant = etudiant;
        this.cours = cours;
        this.valeur = valeur;
    }

    public Etudiant getEtudiant() {
        return this.etudiant;
    }

    public Cours getCours() {
        return this.cours;
    }

    public double getValeur() {
        return this.valeur;
    }

    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }

    public void setCours(Cours cours) {
        this.cours = cours;
    }

    public void setValeur(double valeur) {
        this.valeur = valeur;
    }

    @Override
    public String toString() {
        return "Note{" +
                "etudiant=" + etudiant +
                ", cours=" + cours +
                ", valeur=" + valeur +
                '}';
    }
}
