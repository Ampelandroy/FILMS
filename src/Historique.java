import java.util.Date;

public class Historique {
    private String id;
    private ContenuVideo contenu;
    private Date dateVisionnage;
    private double progression;

    public Historique(String id, ContenuVideo contenu) {
        this.id = id;
        this.contenu = contenu;
        this.dateVisionnage = new Date();
        this.progression = 0.0;
    }

    public void ajouterProgression(double progressionActuelle) {
        this.progression = progressionActuelle;
    }

    public ContenuVideo getContenu() {
        return this.contenu;
    }
}