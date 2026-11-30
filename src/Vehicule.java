/** Un véhicule qui stationne dans le parking. */
public class Vehicule {

    public static final int MINUTES_GRATUITES = 30;
    public static final int HEURES_FORFAIT = 6;

    private final String immatriculation;

    public Vehicule(String immatriculation) {
        this.immatriculation = immatriculation;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public String getType() {
        return "Véhicule";
    }

    /** Tarif d'une heure de stationnement, en euros. */
    public double tarifHoraire() {
        return 2.00;
    }

    /** Prix d'un stationnement de la durée indiquée. */
    public double calculerTarif(int minutes) {

        if (minutes <= MINUTES_GRATUITES) {
            return 0;
        }

        int heures = (minutes + 59) / 60; // toute heure commencée est due

        double prix;

        if (heures > HEURES_FORFAIT) {
            prix = HEURES_FORFAIT * tarifHoraire();

        } else if (heures > 3) {
            prix = heures * tarifHoraire() * 0.9;

        } else {
            prix = heures * tarifHoraire();
        }

        return prix;
    }

    @Override
    public String toString() {
        return getType() + " " + immatriculation;
    }
}
