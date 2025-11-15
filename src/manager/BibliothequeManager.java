package manager;

import model.Adherent;
import model.Document;
import model.Emprunt;

import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class BibliothequeManager {
    private ArrayList<Document> documents;
    private ArrayList<Adherent> adherents;
    private ArrayList<Emprunt> emprunts;

    public BibliothequeManager(ArrayList<Emprunt> emprunts, ArrayList<Adherent> adherents, ArrayList<Document> documents) {
        this.emprunts = emprunts;
        this.adherents = adherents;
        this.documents = documents;
    }

    public ArrayList<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(ArrayList<Document> documents) {
        this.documents = documents;
    }

    public ArrayList<Adherent> getAdherents() {
        return adherents;
    }

    public void setAdherents(ArrayList<Adherent> adherents) {
        this.adherents = adherents;
    }

    public ArrayList<Emprunt> getEmprunts() {
        return emprunts;
    }

    public void setEmprunts(ArrayList<Emprunt> emprunts) {
        this.emprunts = emprunts;
    }

    /* ------------- Gestion des Documents ------------- */

    public void ajouterDoc(Document document){
        if (!documents.contains(document)) {
            documents.add(document);
        } else {
            System.out.println("Ce document est déjà dans la bibliothèque !");
        };
    }

    public void supprimerDoc(Document document){
        documents.removeIf(doc -> doc.equals(document));
    }

    /*public ArrayList<Document> rechercheParTitre(String titre){
        return null;
    }*/

    /*public ArrayList<Document> rechercheParAuteur(String auteur){
        return null;
    }*/

    public List<Document> rechercherDoc(String motCle) {
        List<Document> resultats = new ArrayList<>();
        String recherche = motCle.toLowerCase();
        for (Document d : documents) {
            if (d.getTitle().toLowerCase().contains(recherche)
                    || d.getAutor().toLowerCase().contains(recherche)) {
                resultats.add(d);
            }
        }
        return resultats;
    }

    public List<Document> getDocDispo(){
        List<Document> resultats = new ArrayList<>();
        for(Document d : documents){
            if(d.getDispo()){
                resultats.add(d);
            }
        }
        return resultats;
    }

    /* ------------- Gestion des Adhérents ------------- */

    public void ajouterAdh(Adherent adherent){
        if (!adherents.contains(adherent)) {
            adherents.add(adherent);
        } else {
            System.out.println("Cet adhérent est déjà inscrit dans la bibliothèque !");
        };
    }

    public void supprimerAdh(Adherent adherent){
        adherents.removeIf(adh -> adh.equals(adherent));
    }

    public void modifierAdh(Adherent adherent){
        for(Adherent adh : adherents){
            if(adh.getId()==adherent.getId()){
                adh.setNom(adherent.getNom());
                adh.setPrenom(adherent.getPrenom());
                adh.setPenalite(adherent.getPenalite());
            }
        }
    }

    public Adherent rechercherAdhParID(int id){
        for(Adherent adh : adherents){
            if(adh.getId()==id){
                return adh;
            }
        }
        System.out.println("Pas d'adhérent avec cet ID!");
        return null;
    }

    /* ------------- Gestion des Emprunts ------------- */

    public void emprunter(Document d,Adherent a){
        int nbEmpruntAdh = 0;
        //supposons que le nb d'emprunts simul soit de 5
        for(Emprunt emprunt : emprunts){
            if(emprunt.getEmprunteur()==a){
                nbEmpruntAdh++;
            }
        }
        if(nbEmpruntAdh>5) {
            System.out.println("L'adhérent à déjà trop d'emprunts!");
            return;
        }
        if(!d.getDispo()){
            System.out.println("Document non disponible");
            return;
        }
        if(a.getPenalite()!=0){
            System.out.println("L'adhérent a une pénalité : "+a.getPenalite()+"\u20ac");
            return;
        }
        d.setDispo(false);
        emprunts.add(new Emprunt(d,a));
    }

    public void retourner(Emprunt e){
        if(!emprunts.contains(e)){
            System.out.println("Cet emprunt n'existe pas!");
            return;
        }
        LocalDate dateRetourReelle = LocalDate.now();
        e.setDateRetourReelle(dateRetourReelle);

        LocalDate datePrevue = e.getDateRetourPrevu();

        if (dateRetourReelle.isAfter(datePrevue)) {
            long joursRetard = ChronoUnit.DAYS.between(datePrevue, dateRetourReelle);
            double penalite = joursRetard * 0.50;
            Adherent adh = e.getEmprunteur();
            adh.setPenalite(adh.getPenalite() + penalite);
        }
        e.getDoc().setDispo(true);
        System.out.println("Retour enregistré pour cet emprunt");
    }

    public List<Emprunt> getEmpruntsEnCours(){
        List<Emprunt> resultats = new ArrayList<>();
        for(Emprunt emprunt : emprunts){
            if(emprunt.getDateRetourReelle()==null){
                resultats.add(emprunt);
            }
        }
        return resultats;
    }

    public List<Emprunt> getEmpruntEnRetard(){
        List<Emprunt> resultats = new ArrayList<>();
        LocalDate dateRetourReelle = LocalDate.now();
        for(Emprunt emprunt : emprunts){
            if(emprunt.getDateRetourReelle()==null && dateRetourReelle.isAfter(emprunt.getDateRetourPrevu())){
                resultats.add(emprunt);
            }
        }
        return resultats;
    }

}
