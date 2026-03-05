import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdherentDAO {

    // ─── INSERT ───────────────────────────────────────────────
    public void inserer(Adherent adherent) {
        String sql = "INSERT INTO adherent(id, nom) VALUES (?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, adherent.getId());
            ps.setString(2, adherent.getNom());
            ps.executeUpdate();
            System.out.println("✅ Adhérent inséré : " + adherent.getNom());

        } catch (SQLException e) {
            System.err.println("Erreur lors de l'insertion : " + e.getMessage());
        }
    }

    // ─── SELECT ALL ───────────────────────────────────────────
    public List<Adherent> lister() {
        List<Adherent> liste = new ArrayList<>();
        String sql = "SELECT * FROfM adherent";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id     = rs.getInt("id");
                String nom = rs.getString("nom");
                // Abonnement non stocké en base → on met null
                liste.add(new Adherent(id, nom, null));
            }

        } catch (SQLException e) {
            System.err.println("Erreur lors de la lecture : " + e.getMessage());
        }

        return liste;
    }

    // ─── UPDATE ───────────────────────────────────────────────
    public void modifier(Adherent adherent) {
        String sql = "UPDATE adherent SET nom = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, adherent.getNom());
            ps.setInt(2, adherent.getId());
            ps.executeUpdate();
            System.out.println("✅ Adhérent modifié : id=" + adherent.getId() + " → " + adherent.getNom());

        } catch (SQLException e) {
            System.err.println("Erreur lors de la modification : " + e.getMessage());
        }
    }

    // ─── DELETE ───────────────────────────────────────────────
    public void supprimer(int id) {
        String sql = "DELETE FROM adherent WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("✅ Adhérent supprimé : id=" + id);

        } catch (SQLException e) {
            System.err.println("Erreur lors de la suppression : " + e.getMessage());
        }
    }

    // ─── SELECT BY ID (bonus) ─────────────────────────────────
    public Adherent trouverParId(int id) {
        String sql = "SELECT * FROM adherent WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Adherent(rs.getInt("id"), rs.getString("nom"), null);
                }
            }

        } catch (SQLException e) {
            System.err.println("Erreur lors de la recherche : " + e.getMessage());
        }

        throw new AdherentNotFoundException(id);
    }

    // ─── BONUS 2 — Recherche par nom ──────────────────────────
    public List<Adherent> rechercherParNom(String nom) {
        List<Adherent> liste = new ArrayList<>();
        String sql = "SELECT * FROM adherent WHERE nom LIKE ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + nom + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    liste.add(new Adherent(rs.getInt("id"), rs.getString("nom"), null));
                }
            }

        } catch (SQLException e) {
            System.err.println("Erreur lors de la recherche par nom : " + e.getMessage());
        }

        return liste;
    }
}