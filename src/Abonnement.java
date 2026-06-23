import java.util.Date;

public class Abonnement {
    private String id;
    private String type;
    private double prix;
    private Date dateDebut;
    private StatutAbonnement statut;

    public Abonnement(String id, String type, double prix) {
        this.id = id;
        this.type = type;
        this.prix = prix;
        this.dateDebut = new Date();
        this.statut = StatutAbonnement.ACTIF;
    }

    public double getPrix() {
        return prix;
    }

    public StatutAbonnement getStatut() {
        return statut;
    }
}
