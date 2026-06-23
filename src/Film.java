public class Film extends ContenuVideo {
    private int dureeMinutes;

    public Film(String id, String titre, String description, int anneeSortie, int dureeMinutes) {
        super(id, titre, description, anneeSortie);
        this.dureeMinutes = dureeMinutes;
    }
}
