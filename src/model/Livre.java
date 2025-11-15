package model;

public class Livre extends Document {
    private int ISBN;
    private int nbPage;

    public Livre(int id,String title, String autor, int anneePublication, int ISBN, int nbPage) {
        super(id,title, autor, anneePublication);
        this.ISBN = ISBN;
        this.nbPage = nbPage;
    }

    public Livre(String title, String autor, int anneePublication, int ISBN, int nbPage) {
        super(title, autor, anneePublication);
        this.ISBN = ISBN;
        this.nbPage = nbPage;
    }

    public int getISBN() {
        return ISBN;
    }

    public void setISBN(int ISBN) {
        this.ISBN = ISBN;
    }

    public int getNbPage() {
        return nbPage;
    }

    public void setNbPage(int nbPage) {
        this.nbPage = nbPage;
    }

    @Override
    public String toString(){
        return "model.Document{" +
                "id=" + getId() +
                "ISBN="+ISBN+
                ", title='" + getTitle() + '\'' +
                ", autor='" + getAutor() + '\'' +
                "nombre de pages="+nbPage+
                ", annee de publication=" + getAnneePublication() +
                ", disponibilité=" + getDispo() +
                '}';
    }
}
