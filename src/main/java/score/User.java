package score;

public class User {
    
    final int VALEUR_LIGNE = 1;
    String name;
    int pts;

    public User(String name, int pts){
        this.name = name;
        this.pts = pts;
    }
    public User(String name){
        this(name, 0);
    }
    public int getPts() {return pts;}
    public String getName() {return name;}

    public void setName(String name) {this.name = name;}
    public void setPts(int pts) {this.pts = pts;}

    public void ajouterpts(int val){
        this.pts += val;
    }
    
    public void ptsLigne(boolean lignefini){
        if (lignefini){
            this.pts += VALEUR_LIGNE;
        }
    }
}
