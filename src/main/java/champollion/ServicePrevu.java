package champollion;

/**
 * Service prévu d'un enseignant pour une UE : volumes en heures de CM, TD et TP.
 */
public class ServicePrevu {
    private int volumeCM;
    private int volumeTD;
    private int volumeTP;

    public void ajoute(int cm, int td, int tp) {
        volumeCM += cm;
        volumeTD += td;
        volumeTP += tp;
    }

    public int getVolumeCM() {
        return volumeCM;
    }

    public int getVolumeTD() {
        return volumeTD;
    }

    public int getVolumeTP() {
        return volumeTP;
    }

    /**
     * Volume prévu pour un type d'intervention donné.
     */
    public int getVolume(TypeIntervention type) {
        switch (type) {
            case CM: return volumeCM;
            case TD: return volumeTD;
            case TP: return volumeTP;
            default: throw new IllegalArgumentException("Type inconnu : " + type);
        }
    }

    /**
     * Calcul en heures "équivalent TD", non arrondi.
     */
    public double heuresEquivTD() {
        return 1.5 * volumeCM + 1.0 * volumeTD + 0.75 * volumeTP;
    }
}