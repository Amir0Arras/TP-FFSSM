/**
 * @(#) Plongee.java
 */
package FFSSM;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class Plongee {

	public Site lieu;

	public DiplomeDeMoniteur chefDePalanquee;

	public LocalDate date;

	public int profondeur;

	public int duree;

    private final Set<Plongeur> participants = new HashSet<>();

	public Plongee(Site lieu, DiplomeDeMoniteur chefDePalanquee, LocalDate date, int profondeur, int duree) {
		this.lieu = lieu;
		this.chefDePalanquee = chefDePalanquee;
		this.date = date;
		this.profondeur = profondeur;
		this.duree = duree;
	}

	public void ajouteParticipant(Plongeur participant) {
		// Ajoute un participant à la palanquée
        if (participant != null) {
            participants.add(participant);
        }
	}

	/**
	 * Détermine si la plongée est conforme. 
	 * Une plongée est conforme si tous les plongeurs de la palanquée ont une
	 * licence valide à la date de la plongée
	 * @return vrai si la plongée est conforme
	 */
	public boolean estConforme() {
		// Tous les participants doivent avoir au moins une licence valide à la date
        for (Plongeur p : participants) {
            boolean hasValid = false;
            for (Licence l : p.getLicences()) {
                if (l != null && l.estValide(this.date)) {
                    hasValid = true;
					break;
                }
            }
            if (!hasValid) {
                return false;
	
            }
        }
        return true;
	}

    public Set<Plongeur> getParticipants() {
        return new HashSet<>(participants);
    }

}
