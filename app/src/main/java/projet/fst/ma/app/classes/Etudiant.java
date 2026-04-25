package projet.fst.ma.app.classes;

public class Etudiant {
    private int identifiantttt;
    private String nomm;
    private String prenommm;

    public Etudiant(String Nomm, String Prenomm) {
        this.nomm = Nomm;
        this.prenommm = Prenomm;
    }

    public Etudiant() { }

    public int getId() {
        return identifiantttt;
    }

    public void setId(int id) {
        this.identifiantttt = id;
    }

    public String getNom() {
        return nomm;
    }

    public void setNom(String nom) {
        this.nomm = nom;
    }

    public String getPrenom() {
        return prenommm;
    }

    public void setPrenom(String prenom) {
        this.prenommm = prenom;
    }
}