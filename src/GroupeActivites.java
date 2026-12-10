import java.util.ArrayList;
import java.util.List;

// agrégation avec Activite (les activités existent sans le groupe)
public class GroupeActivites {
    private String horaire;
    private int nbMaxPlaces;
    private List<Activite> activites = new ArrayList<>();
    private List<Inscription> inscriptions = new ArrayList<>();

    public GroupeActivites(String horaire, int nbMaxPlaces) {
        this.horaire = horaire;
        this.nbMaxPlaces = nbMaxPlaces;
    }

    public void ajouterActivite(Activite a){
        activites.add(a);
    }
    public void ajouterInscription(Inscription i) { inscriptions.add(i); }

    public boolean verifierPlaces() {
        if (inscriptions.size() < nbMaxPlaces) {
            return true;
        }
        return false;
    }

    public double getPrix() {
        double total = 0;
        for (int i = 0; i < activites.size(); i++) {
            total += activites.get(i).getPrix();
        }
        return total;
    }

    public String toString() {
        List<String> noms = new ArrayList<>();
        for (Activite a : activites) noms.add(a.getNom());
        return String.join(" + ", noms) + " | " + horaire;
    }
}
