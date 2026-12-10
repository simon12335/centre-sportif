public class Activite {
    private String nom;
    private String niveau;
    private double prix;

    public Activite(String nom, String niveau, double prix) {
        this.nom = nom;
        this.niveau = niveau;
        this.prix = prix;
    }

    public String toString() {
        String s = nom + " (" + niveau + ") - " + prix + " $";
        return s;
    }

    public String getNom() {
        return nom;
    }
    public double getPrix(){ return prix; }
}
