import java.util.List;
import java.util.ArrayList;

public class Client extends Utilisateur {
    private Abonnement abonnement;
    private List<ContenuVideo> favoris;
    private List<ContenuVideo> aRegarderPlusTard;
    private List<String> historiqueRecherche;
    private List<Historique> historiqueVisionnage; // Modifié ici

    public Client(String id, String nom, String email, String motDePasse) {
        super(id, nom, "", email, motDePasse); // Ajout d'un paramètre vide pour le prénom car Utilisateur en attend 5
        this.favoris = new ArrayList<>();
        this.aRegarderPlusTard = new ArrayList<>();
        this.historiqueRecherche = new ArrayList<>();
        this.historiqueVisionnage = new ArrayList<>(); // Modifié ici
    }

    public void souscrireAbonnement(Abonnement nouvelAbonnement) {
        this.abonnement = nouvelAbonnement;
    }

    public Abonnement getAbonnement() {
        return abonnement;
    }

    public void ajouterFavoris(ContenuVideo contenu) {
        if (!favoris.contains(contenu)) {
            favoris.add(contenu);
        }
    }

    public void programmerVisionnage(ContenuVideo contenu) {
        if (!aRegarderPlusTard.contains(contenu)) {
            aRegarderPlusTard.add(contenu);
        }
    }

    public void rechercher(String requete) {
        historiqueRecherche.add(requete);
    }

    public void regarder(ContenuVideo contenu) {
        Historique nouvelHistorique = new Historique(this.id, contenu);
        historiqueVisionnage.add(nouvelHistorique);
        contenu.incrementerVues();
    }

    public List<Historique> getHistoriqueVisionnage() {
        return historiqueVisionnage;
    }
}