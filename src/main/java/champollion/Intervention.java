package champollion;

import java.time.LocalDate;

/**
 * Une intervention planifiée : date, heure de début, durée, salle, UE et type.
 */
public class Intervention {
    private final LocalDate debut;
    private final int heureDebut;
    private final int duree;
    private final Salle salle;
    private final UE ue;
    private final TypeIntervention type;
    private boolean annule = false;

    public Intervention(LocalDate debut, int heureDebut, int duree, Salle salle, UE ue, TypeIntervention type) {
        this.debut = debut;
        this.heureDebut = heureDebut;
        this.duree = duree;
        this.salle = salle;
        this.ue = ue;
        this.type = type;
    }

    public LocalDate getDebut() {
        return debut;
    }

    public int getHeureDebut() {
        return heureDebut;
    }

    public int getDuree() {
        return duree;
    }

    public Salle getSalle() {
        return salle;
    }

    public UE getUE() {
        return ue;
    }

    public TypeIntervention getType() {
        return type;
    }

    public boolean isAnnule() {
        return annule;
    }
}