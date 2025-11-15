package app;

import manager.Bibliotheque;
import model.Document;
import model.Livre;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Bibliotheque b = new Bibliotheque();
        b.add(new Livre(1,"Harry Potter à l'école des sorciers", "J.K. Rowling", 1992,1,1999));
        b.add(new Livre( 2,"Les Misérables", "Victor Hugo", 1992,2,199));
        b.add(new Livre( 3,"L'Étranger", "Albert Camus", 1992,3,1999));
        b.add(new Livre( 4,"Le Petit Prince", "Antoine de Saint-Exupéry", 1992,4,1999));

        Scanner sc = new Scanner(System.in);
        String saisie = "";

        System.out.println("Tape ta recherche (tape 'exit' pour quitter) :");

        while (true) {
            System.out.print("> ");
            String ajout = sc.nextLine();
            if (ajout.equalsIgnoreCase("exit")) break;
            saisie = ajout; // on peut aussi faire saisie += ajout; si tu veux que ça s’ajoute lettre par lettre
            List<Document> resultats = b.rechercher(saisie);
            if (resultats.isEmpty()) {
                System.out.println("Aucun résultat trouvé pour : " + saisie);
            } else {
                System.out.println("Résultats pour \"" + saisie + "\" :");
                for (Document d : resultats) {
                    System.out.println("• " + d);
                }
            }
            System.out.println();
        }

        sc.close();
    }
}