import java.time.LocalDate;

public class Paiement {
    private double montant;
    private LocalDate datePaiement = LocalDate.now();

    public Paiement(double montant){
        this.montant = montant;
    }
}
