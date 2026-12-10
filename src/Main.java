public class Main {
    public static void main(String[] args) {
        // activités
        Activite karate = new Activite("Karaté", "débutant", 80);
        Activite taekwondo = new Activite("Taekwondo", "débutant", 90);
        Activite kickboxing = new Activite("Kickboxing", "intermédiaire", 100);

        // groupes
        GroupeActivites g1 = new GroupeActivites("Lundi 18h", 10);
        g1.ajouterActivite(karate);
        
        GroupeActivites g2 = new GroupeActivites("Mercredi 19h", 10);
        g2.ajouterActivite(taekwondo);
        g2.ajouterActivite(kickboxing);

        System.out.println("Activités : " + karate + ", " + taekwondo + ", " + kickboxing);

        // inscriptions du membre
        Membre simon = new Membre("1001", "1234", "Simon", "Montréal", "514-555-0000");
        Inscription i1 = simon.sInscrire(g1);
        simon.sInscrire(g2);
        simon.consulterHoraire();

        // facture
        //System.out.println(g1);
        System.out.println("Total à payer : " + simon.getFacture().calculerTotal() + " $");
        simon.getFacture().payer();
        System.out.println("Total après paiement : " + simon.getFacture().calculerTotal() + " $");

        // annulation
        simon.annulerInscription(i1);
        simon.consulterHoraire();
        simon.modifierDossier("Laval", "514-111-2222");
    }
}
