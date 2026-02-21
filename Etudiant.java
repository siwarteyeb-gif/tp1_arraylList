package tp1_collection;
import java.util.ArrayList;

public class Etudiant implements Statisticable,Comparable<Etudiant>{
	private String mat;
	private String nom;
	ArrayList<Note>notes=new ArrayList<Note>();
	public Etudiant(String mat,String nom) {
		this.mat=mat;
		this.nom=nom;
	}
	public String getMat() {
		return mat;
	}
	public void setMat(String mat) {
		this.mat = mat;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	
	
    public void addNote(Note n) {
        notes.add(n);
    }

    public ArrayList<Note> getNotes() {
        return notes;
    }
    public float moyen(ArrayList<Note>notes) {
    	float moy=0;
    	for(int i=0;i<notes.size();i++) {
    		moy+=notes.get(i).getNote();
    	}
    	return moy/notes.size();
    	
    }
    public float getValue() {
		return moyen(notes);
		}
    public int compareTo(Etudiant e) {
        return Float.compare(this.getValue(), e.getValue());
    }    
    }
