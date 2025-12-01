/**
 * @(#) Moniteur.java
 */
package FFSSM;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DiplomeDeMoniteur {

    private final int numeroDiplome;
    private final Plongeur possesseur;

    // Liste des embauches
    private final List<Embauche> emplois = new ArrayList<>();

    public DiplomeDeMoniteur(Plongeur possesseur, int numeroDiplome) {
        this.numeroDiplome = numeroDiplome;
        this.possesseur = possesseur;
    }

    /**
     * Si ce moniteur n'a pas d'embauche, ou si sa dernière embauche est terminée,
     * ce moniteur n'a pas d'employeur.
     * @return l'employeur actuel de ce moniteur ou null s'il n'en a pas
     */
    public Club employeurActuel() {
         // Si la dernière embauche n'a pas de date de fin -> employeur actuel
        if (emplois.isEmpty()) {
            return null;
        }
        Embauche derniere = emplois.get(emplois.size() - 1);
        if (derniere.getFin() == null) {
            return derniere.getEmployeur();
        }
        return null;
    }
    
    /**
     * Enregistrer une nouvelle embauche pour cet employeur
     * @param employeur le club employeur
     * @param debutNouvelle la date de début de l'embauche
     */
    public void nouvelleEmbauche(Club employeur, LocalDate debutNouvelle) {   
         // Si il y a une embauche en cours, on la termine (date de fin = debutNouvelle)
        if (!emplois.isEmpty()) {
            Embauche actuelle = emplois.get(emplois.size() - 1);
            if (actuelle.getFin() == null) {
                actuelle.setFin(debutNouvelle);
            }
        }
        Embauche e = new Embauche(debutNouvelle, this, employeur);
        emplois.add(e);
    }

    public List<Embauche> emplois() {
         // Retourne une copie non modifiable pour éviter manipulation externe
        return Collections.unmodifiableList(emplois);
    }

}
