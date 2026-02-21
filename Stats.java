package tp1_collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Stats {
	public float moyenne(Etudiant e) {
		return e.getValue();
	}
	public float max(Etudiant e) {
		return Collections.max(e.getNotes()).getValue();	}
	public float min(Etudiant e) {
		return Collections.min(e.getNotes()).getValue();
	}
	public float moyenGroup(ArrayList<Etudiant>groupe) {
		float somme=0;
		for(Etudiant e:groupe) {
			somme+=e.getValue();
		}
		return somme/groupe.size();
	}
	public Etudiant meilleur(ArrayList<Etudiant>groupe) {
		return Collections.max(groupe);
	}
	public Etudiant moinsEtud(ArrayList<Etudiant>groupe) {
		return Collections.min(groupe);
	}
	public ArrayList<Etudiant>classerMat(ArrayList<Etudiant>groupe){
		 Collections.sort(groupe,new CompareMatricule());
		 return groupe;
	}
	public ArrayList<Etudiant>classerMoy(ArrayList<Etudiant>groupe){
		 Collections.sort(groupe,new CompareMoyenne());
		 return groupe;
	}
	public ArrayList<Etudiant>classerNom(ArrayList<Etudiant>groupe){
		 Collections.sort(groupe,new CompareNom());
		 return groupe;
	}
	

}
