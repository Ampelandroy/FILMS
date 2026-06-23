import java.util.List;
import java.util.ArrayList;

public class Admin extends Utilisateur {
    private List<ContenuVideo> catalogueFilms;

    public Admin(String id, String nom, String prenom, String email, String motDePasse) {
        super(id, nom, prenom, email, motDePasse);
        this.catalogueFilms = new ArrayList<>();
    }

    public void ajouterFilm(ContenuVideo contenu) {
        catalogueFilms.add(contenu);
    }

    public void supprimerFilm(ContenuVideo contenu) {
        catalogueFilms.remove(contenu);
    }

    public void modifierFilm(ContenuVideo contenuAModifier, String nouveauTitre) {
        if (catalogueFilms.contains(contenuAModifier)) {
            contenuAModifier.setTitre(nouveauTitre);
        }
    }

    public void voirStatistique() {
        System.out.println("Affichage des statistiques globales de la plateforme...");
    }

    public double calculerRevenusTotaux(List<Client> tousLesClients) {
        var totalRevenus = 0.0;
        for (var client : tousLesClients) {
            var abonnement = client.getAbonnement();
            if (abonnement != null && abonnement.getStatut() == StatutAbonnement.ACTIF) {
                totalRevenus += abonnement.getPrix();
            }
        }
        return totalRevenus;
    }
}