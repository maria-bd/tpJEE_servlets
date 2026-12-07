package tp;
public class Etudiant {
    private int id;
    private String nom;
    private String filiere;
    public Etudiant(int id, String nom, String filiere) {
        this.id = id;
        this.nom = nom;
        this.filiere = filiere;
    }
    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getFiliere() { return filiere; }
    public void setNom(String nom) { this.nom = nom; }
    public void setFiliere(String filiere) { this.filiere = filiere; }
    @Override
    public String toString() {
        return id + " | " + nom + " | " + filiere;
    }
}