public class AdherentNotFoundException extends RuntimeException {
    public AdherentNotFoundException(int id) {
        super("Adhérent introuvable avec l'id : " + id);
    }
}