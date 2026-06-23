public class Episode {
    private String id;
    private String titre;
    private int dureeMinutes;
    private int numero;

    public Episode(String id, String titre, int dureeMinutes, int numero) {
        this.id = id;
        this.titre = titre;
        this.dureeMinutes = dureeMinutes;
        this.numero = numero;
    }
}
