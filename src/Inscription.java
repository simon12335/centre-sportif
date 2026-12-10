import java.time.LocalDate;

// classe d'association entre Membre et GroupeActivites
// la date et le statut vont avec le lien
public class Inscription {
    public enum Statut { INSCRITE, PAYEE, ANNULEE }

    private Membre membre;
    private GroupeActivites groupe;
    private LocalDate dateInscription = LocalDate.now();
    private Statut statut = Statut.INSCRITE;
    private Paiement paiement; // 0..1, null si pas paye

    public Inscription(Membre membre, GroupeActivites groupe) {
        this.membre = membre;
        this.groupe = groupe;
    }

    public void payer(Paiement p) {
        paiement = p;
        this.statut = Statut.PAYEE;
    }

    public void annuler(){
        statut = Statut.ANNULEE;
    }

    public double getMontant() { return groupe.getPrix(); }
    public Statut getStatut() { return statut; }
    public GroupeActivites getGroupe() { return groupe; }
}
