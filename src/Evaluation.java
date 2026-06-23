import java.util.Date;

public class Evaluation {
    private String id;
    private double note;
    private String commentaire;
    private Date dateEvaluation;

    public Evaluation(String id, double note, String commentaire) {
        this.id = id;
        this.note = note;
        this.commentaire = commentaire;
        this.dateEvaluation = new Date();
    }

    public void modifierNote(double nouvelleNote, String nouveauCommentaire) {
        this.note = nouvelleNote;
        this.commentaire = nouveauCommentaire;
        this.dateEvaluation = new Date();
    }
}
