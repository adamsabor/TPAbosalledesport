import com.sallesport.exception.AdherentNotFoundException;
import com.sallesport.model.Adherent;
import com.sallesport.model.Reservation;
import com.sallesport.model.Seance;

import java.util.ArrayList;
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
}