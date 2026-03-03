import java.util.ArrayList;
import java.util.List;

public class Reservation {
    private Seance seance;
    private List<Prestation> prestations;
    private StatutReservation statut;

    public Reservation(Seance seance) {
        this.seance = seance;
        this.prestations = new ArrayList<>();
        this.statut = StatutReservation.CONFIRMEE;
    }

    public Seance getSeance()                    { return seance; }
    public List<Prestation> getPrestations()     { return prestations; }
    public StatutReservation getStatut()         { return statut; }

    public void ajouterPrestation(Prestation p) {
        prestations.add(p);
    }

    public double coutPrestations() {
        return prestations.stream().mapToDouble(Prestation::getPrix).sum();
    }

    public void annuler() {
        this.statut = StatutReservation.ANNULEE;
    }

    @Override
    public String toString() {
        return String.format("Reservation[%s | statut=%s | prestations=%s | coût=%.2f€]",
                seance.getNom(), statut, prestations, coutPrestations());
    }
}