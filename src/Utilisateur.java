import java.util.Date;

public abstract class Utilisateur {
    protected String id;
    protected String nom;
    protected String prenom;
    protected String email;
    protected String motDePasse;
    protected Date dateInscription;
    protected boolean estConnecte;

    public Utilisateur(String id, String nom, String prenom, String email, String motDePasse) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.motDePasse = motDePasse;
        this.dateInscription = new Date();
        this.estConnecte = false;
    }

    public boolean seConnecter(String pwd, String emailSaisi) {
        if (this.email.equals(emailSaisi) && this.motDePasse.equals(pwd)) {
            this.estConnecte = true;
            return true;
        }
        return false;
    }

    public void seDeconnecter() {
        this.estConnecte = false;
    }
}
