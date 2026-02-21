package tp1_collection;
import java.util.Comparator;
public class CompareMoyenne implements Comparator<Etudiant>{
	public int compare(Etudiant e,Etudiant b) {
        return Float.compare(e.getValue(), b.getValue());
	}

}
