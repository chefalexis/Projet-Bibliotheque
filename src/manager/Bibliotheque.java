package manager;

import model.Document;

import java.util.ArrayList;
import java.util.List;

public class Bibliotheque {
    private ArrayList<Document> biblio;

    public Bibliotheque(){
        biblio = new ArrayList<Document>();
    }

    public void add(Document document){
        if (!biblio.contains(document)) {
            biblio.add(document);
        } else {
            System.out.println("Ce document est déjà dans la bibliothèque !");
        };
    }

    public void suppr(Document document){
        biblio.removeIf(doc -> doc.equals(document));
    }

    public void affichageBibliotheque(){
        System.out.println("Bibliothèque : \n");
        for(Document doc: biblio){
            System.out.println(doc.toString()+'\n');
        }
    }

    public ArrayList<Document> rechercheParTitre(String titre){
        return null;
    }

    public ArrayList<Document> rechercheParAuteur(String auteur){
        return null;
    }

    public List<Document> rechercher(String motCle) {
        List<Document> resultats = new ArrayList<>();
        String recherche = motCle.toLowerCase();

        for (Document d : biblio) {
            if (d.getTitle().toLowerCase().contains(recherche)
                    || d.getAutor().toLowerCase().contains(recherche)) {
                resultats.add(d);
            }
        }

        return resultats;
    }

}
