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
        Seance s1 = new Seance(1, "Muscu",    LocalDateTime.now().plusDays(2),  20);
        Seance s2 = new Seance(2, "Yoga",     LocalDateTime.now().plusDays(5),  15);
        Seance s3 = new Seance(3, "CrossFit", LocalDateTime.now().minusDays(1), 10); // passée

        // 3. Adhérents
        Abonnement basic    = new AbonnementBasic("BASIC-001",   LocalDate.now(), 3, 29.90);
        Abonnement premium  = new AbonnementPremium("PREM-001",  LocalDate.now(), 6, 49.90, 4);
        Abonnement etudiant = new AbonnementEtudiant("ETU-001",  LocalDate.now(), 12, 19.90, 20);

        Adherent adam  = new Adherent(1, "Adam",  basic);
        Adherent bob   = new Adherent(2, "Bob",   premium);
        Adherent clara = new Adherent(3, "Clara", etudiant);

        // 4. Réservations
        adam.reserver(s1);
        adam.reserver(s3); // séance passée
        adam.getReservations().get(0).ajouterPrestation(serviette);
        adam.getReservations().get(0).ajouterPrestation(coach);

        bob.reserver(s2);
        bob.reserver(s1);
        bob.getReservations().get(0).ajouterPrestation(sauna);
        bob.getReservations().get(0).ajouterPrestation(coach);
        bob.getReservations().get(1).annuler(); // annulée → pas comptée dans les dépenses

        clara.reserver(s1);
        clara.reserver(s2);
        clara.getReservations().get(0).ajouterPrestation(serviette);
        clara.getReservations().get(1).ajouterPrestation(coach);

        // Salle
        SalleDeSport salle = new SalleDeSport();
        salle.ajouterAdherent(adam);
        salle.ajouterAdherent(bob);
        salle.ajouterAdherent(clara);
        salle.ajouterSeance(s1);
        salle.ajouterSeance(s2);
        salle.ajouterSeance(s3);

        // ============================================================
        // PHASE 1 — Affichages de base
        // ============================================================
        System.out.println("=== ADHÉRENTS ===");
        System.out.println(adam);
        System.out.println(bob);
        System.out.println(clara);

        System.out.println("\n=== RÉSERVATIONS FUTURES D'ADAM ===");
        adam.reservationsFutures().forEach(System.out::println);

        System.out.println("\n=== ADHÉRENTS AVEC ACCÈS SAUNA ===");
        salle.adherentsAvecSauna().forEach(a -> System.out.println(a.getNom()));

        System.out.println("\n=== CHIFFRE D'AFFAIRES PRESTATIONS ===");
        System.out.printf("Total : %.2f€%n", salle.chiffreAffairesPrestations());

        System.out.println("\n=== TEST EXCEPTION ===");
        try {
            salle.trouverAdherent(99);
        } catch (AdherentNotFoundException e) {
            System.out.println("Exception attrapée : " + e.getMessage());
        }

        // ============================================================
        // PHASE 2 — Logique avancée
        // ============================================================

        System.out.println("\n=== [P2] ADHÉRENTS TRIÉS PAR DÉPENSES (décroissant) ===");
        salle.adherentsParDepenses().forEach(a ->
                System.out.printf("  %s → %.2f€%n", a.getNom(), a.depensesTotales()));

        System.out.println("\n=== [P2] ADHÉRENTS PREMIUM ===");
        salle.adherentsPremium().forEach(a -> System.out.println("  " + a.getNom()));

        System.out.println("\n=== [P2] SÉANCES FUTURES ===");
        salle.seancesFutures().forEach(s -> System.out.println("  " + s));

        System.out.println("\n=== [P2] RÉSERVATIONS CONFIRMÉES D'ADAM ===");
        adam.reservationsConfirmees().forEach(r -> System.out.println("  " + r));

        System.out.println("\n=== [P2] CRÉDITS COACH RESTANTS ===");
        System.out.println("  Adam  : " + adam.creditsCoachRestants());
        System.out.println("  Bob   : " + bob.creditsCoachRestants());
        System.out.println("  Clara : " + clara.creditsCoachRestants());

        System.out.println("\n=== [P2] COÛT TOTAL ABONNEMENTS ===");
        System.out.printf("  Adam  (Basic)    : %.2f€%n", adam.getAbonnement().coutTotal());
        System.out.printf("  Bob   (Premium)  : %.2f€%n", bob.getAbonnement().coutTotal());
        System.out.printf("  Clara (Etudiant -20%%) : %.2f€%n", clara.getAbonnement().coutTotal());

        System.out.println();
        salle.afficherResume();
    }
}
