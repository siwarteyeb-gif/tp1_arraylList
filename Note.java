package tp1_collection;

public class Note implements Statisticable,Comparable<Note>{
	private String intitule;
	private float note;
	public Note(String intitule,float note) {
		this.intitule=intitule;
		this.note=note;
	}
	public String getIntitule() {
		return intitule;
	}
	public void setIntitule(String intitule) {
		this.intitule = intitule;
	}
	public float getNote() {
		return note;
	}
	public void setNote(float note) {
		this.note = note;
	}
    public float getValue() {
        return note;
    }
    public int compareTo(Etudiant e) {
        return Float.compare(this.getValue(),e.getValue());
    }
    public int compareTo(Note n) {
    	if(this.note>n.getNote()) {
    		return 1;
    	}
    	else {
    		if(this.note<n.getNote()) {
    			return -1;
    		}
    		return 0;
    	}
    }
	

}


