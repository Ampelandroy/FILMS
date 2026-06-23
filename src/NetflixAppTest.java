import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class NetflixAppTest {

    private Admin admin;
    private Client clientFidele;
    private Client clientNouveau;
    private Film inception;
    private Film interstellar;
    private List<ContenuVideo> catalogueGlobal;

    @BeforeEach
    void setUp() {
        admin = new Admin("A01", "Format", "Jean", "admin@netflix.com", "adminMdp123");
        clientFidele = new Client("C01", "Dupont", "pierre@email.com", "clientMdp456");
        clientNouveau = new Client("C02", "Martin", "sophie@email.com", "sophieMdp789");

        inception = new Film("F01", "Inception", "Un film de science-fiction mental", 2010, 148);
        inception.getGenres().add(Genre.SCIENCE_FICTION);

        interstellar = new Film("F02", "Interstellar", "Voyage spatial et temporel", 2014, 169);
        interstellar.getGenres().add(Genre.SCIENCE_FICTION);

        catalogueGlobal = new ArrayList<>();
        catalogueGlobal.add(inception);
        catalogueGlobal.add(interstellar);
    }

    @Test
    void testConnexionUtilisateur() {
        assertTrue(clientFidele.seConnecter("clientMdp456", "pierre@email.com"));
        assertFalse(clientFidele.seConnecter("mauvaisMdp", "pierre@email.com"));
        clientFidele.seDeconnecter();
    }

    @Test
    void testCalculRevenusTotauxParAdmin() {
        Abonnement aboPremium = new Abonnement("AB01", "Premium", 15.99);
        clientFidele.souscrireAbonnement(aboPremium);
        List<Client> listeClients = List.of(clientFidele, clientNouveau);
        double revenusTotaux = admin.calculerRevenusTotaux(listeClients);
        assertEquals(15.99, revenusTotaux, 0.001);
    }

    @Test
    void testVisionnageEtIncrementationDesVues() {
        assertEquals(0, inception.getNombreVues(), "Le film ne devrait avoir aucune vue au départ.");
        clientFidele.regarder(inception);
        assertEquals(1, inception.getNombreVues(), "Le nombre de vues du film doit augmenter de 1.");

        var historiqueClient = clientFidele.getHistoriqueVisionnage();
        var dernierHistorique = historiqueClient.get(historiqueClient.size() - 1);
        assertEquals(inception, dernierHistorique.getContenu(), "Le film doit être dans l'historique.");
    }

    @Test
    void testMoteurDeRecommandation() {
        MoteurRecommandation moteur = new MoteurRecommandation();

        List<ContenuVideo> suggestionsMemeGenre = moteur.proposerSuggestions(clientFidele, catalogueGlobal);
        assertTrue(suggestionsMemeGenre.isEmpty());

        clientFidele.regarder(inception);

        List<ContenuVideo> nouvellesSuggestions = moteur.proposerSuggestions(clientFidele, catalogueGlobal);

        assertTrue(nouvellesSuggestions.contains(interstellar), "Le moteur devrait suggérer Interstellar.");
        assertFalse(nouvellesSuggestions.contains(inception), "Le moteur ne doit pas suggérer un film déjà vu.");
    }
}