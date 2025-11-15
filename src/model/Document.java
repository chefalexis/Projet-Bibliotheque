package model;

public abstract class Document {
    private static int nbDocument = 0;
    private int id;
    private String title;
    private String autor;
    private int anneePublication;
    private boolean dispo;


    public Document(String title, String autor, int anneePublication) {
        this.title = title;
        this.id = ++nbDocument;
        this.autor = autor;
        this.anneePublication = anneePublication;
        dispo = true;
    }
    public Document(int id,String title, String autor, int anneePublication) {
        this.title = title;
        this.id = id;
        this.autor = autor;
        this.anneePublication = anneePublication;
        dispo = true;
        nbDocument++;
    }

    public int getId() {
        return id;
    }

    public static int getNbDocument() {
        return nbDocument;
    }

    public String getTitle() {
        return title;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnneePublication() {
        return anneePublication;
    }

    public boolean getDispo() { return dispo; } // true si il est dispo , false sinon

    public void setDispo(boolean dispo) {
        this.dispo = dispo;
    }

    @Override
    public String toString() {
        return "model.Document{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", autor='" + autor + '\'' +
                ", annee de publication=" + anneePublication +
                ", disponibilité=" + dispo +
                '}';
    }

}
