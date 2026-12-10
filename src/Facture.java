import java.util.ArrayList;
import java.util.List;

// association avec Inscription
public class Facture {
    private List<Inscription> inscriptions = new ArrayList<>();

    public void ajouterInscription(Inscription i) {
        inscriptions.add(i);
    }

    //juste celles pas payees
    public double calculerTotal() {
        double total = 0;
        for (Inscription i : inscriptions) {
            if(i.getStatut() == Inscription.Statut.INSCRITE){
                total = total + i.getMontant();
            }
        }
        return total;
    }

    // un paiement par inscription
    public void payer() {
        for (Inscription i : inscriptions) {
            if (i.getStatut() == Inscription.Statut.INSCRITE) {
                i.payer(new Paiement(i.getMontant()));
            }
        }
    }
}
