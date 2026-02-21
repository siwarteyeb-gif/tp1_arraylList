package tp1_collection;

import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {

        Etudiant e1 = new Etudiant("MAT001", "Ali");
        Etudiant e2 = new Etudiant("MAT003", "Sarra");
        Etudiant e3 = new Etudiant("MAT002", "Mohamed");
        e1.addNote(new Note("Math", 15));
        e1.addNote(new Note("Java", 12));
        e1.addNote(new Note("Algo", 14));

        e2.addNote(new Note("Math", 18));
        e2.addNote(new Note("Java", 16));
        e2.addNote(new Note("Algo", 17));

        e3.addNote(new Note("Math", 10));
        e3.addNote(new Note("Java", 11));
        e3.addNote(new Note("Algo", 9));

        ArrayList<Etudiant> groupe = new ArrayList<>();
        groupe.add(e1);
        groupe.add(e2);
        groupe.add(e3);

        Stats stats = new Stats();

        System.out.println("= Statistiques par étudiant =");
        for (Etudiant e : groupe) {
            System.out.println("Etudiant : " + e.getNom());
            System.out.println("Moyenne : " + stats.moyenne(e));
            System.out.println("Meilleure note : " + stats.max(e));
            System.out.println("Moins bonne note : " + stats.min(e));
        }

        System.out.println("= Statistiques du groupe =");
        System.out.println("Moyenne du groupe : " + stats.moyenGroup(groupe));
        System.out.println("Meilleur étudiant : " + stats.meilleur(groupe).getNom());
        System.out.println("Moins bon étudiant : " + stats.moinsEtud(groupe).getNom());

        System.out.println("\n= Tri par matricule =");
        stats.classerMat(groupe);
        for (Etudiant e : groupe) {
            System.out.println(e.getMat() + " - " + e.getNom());
        }

        System.out.println("\n= Tri par moyenne =");
        stats.classerMoy(groupe);
        for (Etudiant e : groupe) {
            System.out.println(e.getNom() + " - " + e.getValue());
        }

        System.out.println("\n= Tri par nom =");
        stats.classerNom(groupe);
        for (Etudiant e : groupe) {
            System.out.println(e.getNom());
        }
    }
}
