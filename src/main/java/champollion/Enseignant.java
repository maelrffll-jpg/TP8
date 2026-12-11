package champollion;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Un enseignant est caractérisé par les informations suivantes : son nom, son adresse email, et son service prévu,
 * et son emploi du temps.
 */
public class Enseignant extends Personne {

    private final Map<UE, ServicePrevu> services = new HashMap<>();
    private final List<Intervention> interventions = new ArrayList<>();

    public Enseignant(String nom, String email) {
        super(nom, email);
    }

    /**
     * Calcule le nombre total d'heures prévues pour cet enseignant en "heures équivalent TD", arrondi à l'entier le
     * plus proche. Le calcul est fait sur le total, pas UE par UE.
     *
     * @return le nombre total d'heures "équivalent TD" prévues pour cet enseignant
     */
    public int heuresPrevues() {
        double total = 0;
        for (ServicePrevu service : services.values()) {
            total += service.heuresEquivTD();
        }
        return (int) Math.round(total);
    }

    /**
     * Calcule le nombre total d'heures prévues pour cet enseignant dans l'UE spécifiée en "heures équivalent TD",
     * arrondi à l'entier le plus proche.
     *
     * @param ue l'UE concernée
     * @return le nombre d'heures "équivalent TD" prévues dans cette UE, 0 si l'UE n'est pas enseignée
     */
    public int heuresPrevuesPourUE(UE ue) {
        ServicePrevu service = services.get(ue);
        if (service == null) {
            return 0;
        }
        return (int) Math.round(service.heuresEquivTD());
    }

    /**
     * Ajoute un enseignement au service prévu pour cet enseignant.
     *
     * @param ue l'UE concernée
     * @param volumeCM le volume d'heures de cours magistral
     * @param volumeTD le volume d'heures de TD
     * @param volumeTP le volume d'heures de TP
     */
    public void ajouteEnseignement(UE ue, int volumeCM, int volumeTD, int volumeTP) {
        services.computeIfAbsent(ue, k -> new ServicePrevu()).ajoute(volumeCM, volumeTD, volumeTP);
    }

    /**
     * Indique si l'enseignant est en sous-service (moins de 192 heures "équivalent TD" prévues).
     *
     * @return true si le service prévu est inférieur à 192 heures
     */
    public boolean enSousService() {
        return heuresPrevues() < 192;
    }

    /**
     * Volume horaire restant à planifier pour une UE et un type d'intervention donnés.
     *
     * @param ue l'UE concernée
     * @param type le type d'intervention
     * @return le volume prévu moins le volume déjà planifié, 0 si l'UE n'est pas enseignée
     */
    public int resteAPlanifier(UE ue, TypeIntervention type) {
        ServicePrevu service = services.get(ue);
        if (service == null) {
            return 0;
        }
        int planifie = 0;
        for (Intervention inter : interventions) {
            if (inter.getUE().equals(ue) && inter.getType() == type) {
                planifie += inter.getDuree();
}
        }
        return service.getVolume(type) - planifie;
    }

    /**
     * Ajoute une intervention planifiée pour cet enseignant, si le service prévu le permet.
     *
     * @param inter l'intervention à ajouter
     * @throws IllegalArgumentException si l'UE n'est pas enseignée, ou si la durée dépasse le volume restant à planifier
     */
    public void ajouteIntervention(Intervention inter) {
        UE ue = inter.getUE();
        TypeIntervention type = inter.getType();

        if (!services.containsKey(ue)) {
            throw new IllegalArgumentException("L'enseignant n'enseigne pas l'UE " + ue.getIntitule());
        }
        if (inter.getDuree() > resteAPlanifier(ue, type)) {
            throw new IllegalArgumentException("Volume " + type + " insuffisant dans l'UE " + ue.getIntitule());
        }
        interventions.add(inter);
    }
}