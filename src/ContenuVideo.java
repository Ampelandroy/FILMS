import java.util.List;
import java.util.ArrayList;

public abstract class ContenuVideo {
    protected String id;
    protected String titre;
    protected String description;
    protected List<Genre> genres;
    protected List<Langue> languesDisponibles;
    protected int anneeSortie;
    protected int nombreVues;
    protected double noteMoyenne;

    public ContenuVideo(String id, String titre, String description, int anneeSortie) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.anneeSortie = anneeSortie;
        this.genres = new ArrayList<>();
        this.languesDisponibles = new ArrayList<>();
        this.nombreVues = 0;
    }

    public List<Genre> getGenres() {
        return genres;
    }

    public void incrementerVues() {
        this.nombreVues++;
    }

    // Ajouts pour l'encapsulation et les tests
    public void setTitre(String nouveauTitre) {
        this.titre = nouveauTitre;
    }

    public int getNombreVues() {
        return this.nombreVues;
    }
}