
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // 1. Prestations
        Prestation sauna     = new Prestation("SAUNA",     "Accès sauna",        5.0);
        Prestation coach     = new Prestation("COACH",     "Séance coach",      25.0);
        Prestation serviette = new Prestation("SERVIETTE", "Location serviette", 2.0);

        // 2. Séances
        Seance s1 = new Seance(1, "Muscu",  LocalDateTime.now().plusDays(2),  20);
        Seance s2 = new Seance(2, "Yoga",      LocalDateTime.now().plusDays(5),  15);
        Seance s3 = new Seance(3, "CrossFit",  LocalDateTime.now().minusDays(1), 10); // passée

        // 3. Adhérents
        Abonnement basic   = new AbonnementBasic("BASIC-001",   LocalDate.now(), 3, 29.90);
        Abonnement premium = new AbonnementPremium("PREM-001",  LocalDate.now(), 6, 49.90, 4);

        Adherent adam = new Adherent(1, "Adam", basic);
        Adherent bob   = new Adherent(2, "Bob",   premium);

        // 4. Réservations
        adam.reserver(s1);
        adam.reserver(s3); // séance passée
        adam.getReservations().get(0).ajouterPrestation(serviette);
        adam.getReservations().get(0).ajouterPrestation(coach);

        bob.reserver(s2);
        bob.reserver(s1);
        bob.getReservations().get(0).ajouterPrestation(sauna);
        bob.getReservations().get(0).ajouterPrestation(coach);
        bob.getReservations().get(1).annuler(); // on annule la 2e réservation de Bob

        // Salle
        SalleDeSport salle = new SalleDeSport();
        salle.ajouterAdherent(adam);
        salle.ajouterAdherent(bob);
        salle.ajouterSeance(s1);
        salle.ajouterSeance(s2);
        salle.ajouterSeance(s3);

        // 5. Affichages
        System.out.println("=== ADHÉRENTS ===");
        System.out.println(adam);
        System.out.println(bob);

        System.out.println("\n=== RÉSERVATIONS FUTURES D'adam ===");
        List<Reservation> futuresadam = adam.reservationsFutures();
        futuresadam.forEach(System.out::println);

        System.out.println("\n=== ADHÉRENTS AVEC ACCÈS SAUNA ===");
        salle.adherentsAvecSauna().forEach(a -> System.out.println(a.getNom()));

        System.out.println("\n=== CHIFFRE D'AFFAIRES PRESTATIONS ===");
        System.out.printf("Total : %.2f€%n", salle.chiffreAffairesPrestations());

        System.out.println("\n=== TEST EXCEPTION ===");
        try {
            salle.trouverAdherent(99);
        } catch (Exception e) {
            System.out.println("Exception attrapée : " + e.getMessage());
        }
    }
}