import java.util.Date;

public class TypePaiement {
    private String id;
    private double montant;
    private Date datePaiement;
    private String statut;
    private String methodePaiement;

    public TypePaiement(String id, double montant, String methodePaiement) {
        this.id = id;
        this.montant = montant;
        this.methodePaiement = methodePaiement;
        this.datePaiement = new Date();
        this.statut = "EN_ATTENTE";
    }

    public void effectuerPaiement() {
        this.statut = "REUSSI";
    }

    public boolean verifierPaiement() {
        return this.statut.equals("REUSSI");
    }
}
