import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Adherent {
    private int id;
    private String nom;
    private Abonnement abonnement;
    private List<Reservation> reservations;

    public Adherent(int id, String nom, Abonnement abonnement) {
        this.id = id;
        this.nom = nom;
        this.abonnement = abonnement;
        this.reservations = new ArrayList<>();
    }

    public int getId()                       { return id; }
    public String getNom()                   { return nom; }
    public Abonnement getAbonnement()        { return abonnement; }
    public List<Reservation> getReservations() { return reservations; }

    public void reserver(Seance s) {
        Reservation r = new Reservation(s);
        reservations.add(r);
    }

    public double depensesTotales() {
        return reservations.stream()
                .filter(r -> r.getStatut() == StatutReservation.CONFIRMEE)
                .mapToDouble(Reservation::coutPrestations)
                .sum();
    }

    public List<Reservation> reservationsFutures() {
        LocalDateTime now = LocalDateTime.now();
        return reservations.stream()
                .filter(r -> r.getSeance().getDateHeure().isAfter(now))
                .collect(Collectors.toList());
    }

    @Override
    public String toString() {
        return String.format("Adherent[%d - %s | %s]", id, nom, abonnement);
    }
}