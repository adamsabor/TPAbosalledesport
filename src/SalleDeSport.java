import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SalleDeSport {
    private List<Adherent> adherents;
    private List<Seance> seances;

    public SalleDeSport() {
        this.adherents = new ArrayList<>();
        this.seances = new ArrayList<>();
    }

    public void ajouterAdherent(Adherent a) { adherents.add(a); }
    public void ajouterSeance(Seance s)     { seances.add(s); }

    public List<Seance> seancesDisponibles() {
        return new ArrayList<>(seances);
    }

    public List<Adherent> adherentsAvecSauna() {
        return adherents.stream()
                .filter(a -> a.getAbonnement().permetAccesSauna())
                .collect(Collectors.toList());
    }

    public double chiffreAffairesPrestations() {
        return adherents.stream()
                .mapToDouble(Adherent::depensesTotales)
                .sum();
    }

    public Adherent trouverAdherent(int id) {
        return adherents.stream()
                .filter(a -> a.getId() == id)
                .findFirst()
                .orElseThrow(() -> new AdherentNotFoundException(id));
    }

    // PHASE 2 — Tri des adhérents par dépenses décroissantes
    public List<Adherent> adherentsParDepenses() {
        return adherents.stream()
                .sorted(Comparator.comparingDouble(Adherent::depensesTotales).reversed())
                .collect(Collectors.toList());
    }

    // PHASE 2 — Adhérents avec abonnement Premium
    public List<Adherent> adherentsPremium() {
        return adherents.stream()
                .filter(a -> a.getAbonnement() instanceof AbonnementPremium)
                .collect(Collectors.toList());
    }

    // PHASE 2 — Séances futures uniquement
    public List<Seance> seancesFutures() {
        java.time.LocalDateTime now = java.time.LocalDateTime.now();
        return seances.stream()
                .filter(s -> s.getDateHeure().isAfter(now))
                .collect(Collectors.toList());
    }

    // PHASE 2 — Résumé global
    public void afficherResume() {
        System.out.println("=== RÉSUMÉ SALLE ===");
        System.out.println("Nombre d'adhérents : " + adherents.size());
        System.out.println("Nombre de séances   : " + seances.size());
        System.out.printf("Chiffre d'affaires  : %.2f€%n", chiffreAffairesPrestations());
        System.out.println("Adhérents avec sauna : " + adherentsAvecSauna().size());
    }
}