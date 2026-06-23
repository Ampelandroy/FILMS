import java.util.List;
import java.util.ArrayList;

public class Serie extends ContenuVideo {
    private List<Saison> saisons;

    public Serie(String id, String titre, String description, int anneeSortie) {
        super(id, titre, description, anneeSortie);
        this.saisons = new ArrayList<>();
    }
}
