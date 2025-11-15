package model;

public class Magazine extends Document {
    private int numero;
    private int periodicite;

    public Magazine(int id,String title, String autor, int anneePublication, int numero, int periodicite) {
        super(id,title, autor, anneePublication);
        this.numero = numero;
        this.periodicite = periodicite;
    }

    public Magazine(String title, String autor, int anneePublication, int numero, int periodicite) {
        super(title, autor, anneePublication);
        this.numero = numero;
        this.periodicite = periodicite;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getPeriodicite() {
        return periodicite;
    }

    public void setPeriodicite(int periodicite) {
        this.periodicite = periodicite;
    }

    @Override
    public String toString(){
        return "model.Document{" +
                "id=" + getId() +
                "numéro="+numero+
                ", title='" + getTitle() + '\'' +
                ", autor='" + getAutor() + '\'' +
                "périodicité='"+periodicite+'\''+
                ", annee de publication=" + getAnneePublication() +
                ", disponibilité=" + getDispo() +
                '}';
    }
}
