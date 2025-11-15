package model;

public class Adherent {
    private static int nbAdherent=0;
    private int id;
    private String nom;
    private String prenom;
    private double penalite;

    public Adherent(String nom,String prenom,Double penalite){
        this.nom = nom;
        this.prenom = prenom;
        this.penalite = penalite;
        id = ++nbAdherent;
    }

    public Adherent(String nom,String prenom){
        this.nom = nom;
        this.prenom = prenom;
        this.penalite = 0;
        id = ++nbAdherent;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public int getId() {
        return id;
    }

    public static int getNbAdherent() {
        return nbAdherent;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public double getPenalite() {
        return penalite;
    }

    public void setPenalite(double penalite) {
        this.penalite = penalite;
    }

    @Override
    public String toString() {
        return "model.Adherent{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", pénalité =" + penalite + "\u20ac" +
                '}';
    }
}
