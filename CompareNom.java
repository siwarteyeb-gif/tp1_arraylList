package tp1_collection;

import java.util.Comparator;

public class CompareNom implements Comparator<Etudiant>{
	public int compare(Etudiant e,Etudiant b) {
		return e.getNom().compareTo(b.getNom());
	}

}
