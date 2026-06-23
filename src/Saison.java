import java.util.List;
import java.util.ArrayList;

public class Saison {
    private int numero;
    private List<Episode> episodes;

    public Saison(int numero) {
        this.numero = numero;
        this.episodes = new ArrayList<>();
    }
}
