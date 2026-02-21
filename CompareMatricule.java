package tp1_collection;

import java.util.Comparator;

public class CompareMatricule implements Comparator<Etudiant>{
	public int compare(Etudiant e,Etudiant b) {
		return e.getMat().compareTo(b.getMat());
	}

}
