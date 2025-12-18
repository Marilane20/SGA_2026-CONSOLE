package entities;

public class Enseignant {

    private String id;
    private String nom;
    private String specialite;


    public Enseignant( String id , String nom ,String specialite){
        this.id = id;
        this.nom = nom;
        this.specialite = specialite;
    }

    public String getNom() {
        return this.nom;
    }

    public String getId() {
        return this.id;
    }

    public String getSpecialite() {
        return this.specialite;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    @Override
    public String toString() {
        return "Enseignant{" +
                "id='" + id + '\'' +
                ", nom='" + nom + '\'' +
                ", specialite='" + specialite + '\'' +
                '}';
    }
}


