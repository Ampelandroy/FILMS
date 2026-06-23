import java.util.List;
import java.util.ArrayList;

public class MoteurRecommandation {
    public List<ContenuVideo> proposerSuggestions(Client client, List<ContenuVideo> catalogueGlobal) {
        var suggestions = new ArrayList<ContenuVideo>();
        var historiqueClient = client.getHistoriqueVisionnage();

        if (historiqueClient.isEmpty()) {
            return suggestions;
        }

        var dernierHistorique = historiqueClient.get(historiqueClient.size() - 1);
        var dernierContenuVu = dernierHistorique.getContenu();
        var genresPreferes = dernierContenuVu.getGenres();

        List<ContenuVideo> contenusVus = new ArrayList<>();
        for (Historique h : historiqueClient) {
            contenusVus.add(h.getContenu());
        }

        for (var contenu : catalogueGlobal) {
            var estDejaVu = contenusVus.contains(contenu);

            if (!estDejaVu) {
                for (var genre : genresPreferes) {
                    if (contenu.getGenres().contains(genre) && !suggestions.contains(contenu)) {
                        suggestions.add(contenu);
                        break;
                    }
                }
            }
        }
        return suggestions;
    }
}