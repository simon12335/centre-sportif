import java.util.ArrayList;
import java.util.List;

// herite de Utilisateur, association avec Facture
public class Membre extends Utilisateur {
    private String adresse;
    private String telephone;
    private Facture facture = new Facture();
    private List<Inscription> inscriptions = new ArrayList<>();

    public Membre(String matricule, String motDePasse, String nom, String adresse, String telephone) {
        super(matricule, motDePasse, nom);
        this.adresse = adresse;
        this.telephone = telephone;
    }

    public Inscription sInscrire(GroupeActivites groupe) {
        if (groupe.verifierPlaces() == false) {
            System.out.println("Groupe complet.");
            return null;
        }
        Inscription insc = new Inscription(this,groupe);
        inscriptions.add(insc);
        groupe.ajouterInscription(insc);
        facture.ajouterInscription(insc);
        return insc;
    }

    public void annulerInscription(Inscription insc) {
        insc.annuler();
    }

    public void consulterHoraire() {
        System.out.println("Horaire de " + nom + " :");
        for (Inscription i : inscriptions) {
            if (i.getStatut() != Inscription.Statut.ANNULEE) {
                System.out.println("  - " + i.getGroupe());
            }
        }
    }

    public void modifierDossier(String adresse, String telephone) {
        this.adresse = adresse;
        this.telephone = telephone;
    }


    public Facture getFacture() {
        return facture;
    }
}
