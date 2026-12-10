// classe parent de Membre
public abstract class Utilisateur {
    protected String matricule;
    protected String motDePasse;
    protected String nom;

    public Utilisateur(String matricule, String motDePasse, String nom) {
        this.matricule = matricule;
        this.motDePasse = motDePasse;
        this.nom = nom;
    }
}