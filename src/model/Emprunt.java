package model;

import java.time.LocalDate;

public class Emprunt {
    private static int nbEmpruntTot;
    private int ID_emprunt;
    private Document doc;
    private Adherent emprunteur;
    private LocalDate dateEmprunt;
    private LocalDate dateRetourPrevu;
    private LocalDate dateRetourReelle;

    public Emprunt(Document doc, Adherent emprunteur) {
        ID_emprunt = ++nbEmpruntTot;
        this.doc = doc;
        this.emprunteur = emprunteur;
        dateEmprunt = LocalDate.now();
        dateRetourPrevu = dateEmprunt.plusDays(7);
    }

    public static int getNbEmpruntTot() {
        return nbEmpruntTot;
    }

    public static void setNbEmpruntTot(int nbEmpruntTot) {
        Emprunt.nbEmpruntTot = nbEmpruntTot;
    }

    public int getID_emprunt() {
        return ID_emprunt;
    }

    public void setID_emprunt(int ID_emprunt) {
        this.ID_emprunt = ID_emprunt;
    }

    public Document getDoc() {
        return doc;
    }

    public void setDoc(Document doc) {
        this.doc = doc;
    }

    public Adherent getEmprunteur() {
        return emprunteur;
    }

    public void setEmprunteur(Adherent emprunteur) {
        this.emprunteur = emprunteur;
    }

    public LocalDate getDateEmprunt() {
        return dateEmprunt;
    }

    public void setDateEmprunt(LocalDate dateEmprunt) {
        this.dateEmprunt = dateEmprunt;
    }

    public LocalDate getDateRetourPrevu() {
        return dateRetourPrevu;
    }

    public void setDateRetourPrevu(LocalDate dateRetourPrevu) {
        this.dateRetourPrevu = dateRetourPrevu;
    }

    public LocalDate getDateRetourReelle() {
        return dateRetourReelle;
    }

    public void setDateRetourReelle(LocalDate dateRetourReelle) {
        this.dateRetourReelle = dateRetourReelle;
    }

    public void ajoutDeJours(int nbJours){
        dateRetourPrevu = dateRetourPrevu.plusDays(nbJours);
    }
}
