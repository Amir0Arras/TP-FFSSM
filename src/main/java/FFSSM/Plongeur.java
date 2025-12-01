package FFSSM;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Plongeur extends Personne {

    private final List<Licence> licences = new ArrayList<>();
    int niveau;

    public Plongeur(String nom) {
        super(nom);
    }

    /**
     * Ajoute une licence pour ce plongeur
     */
    public void ajouteLicence(Licence l) {
        if (l != null) {
            l.setPossesseur(this);
            licences.add(l);
        }
    }

    /**
     * Retourne la liste des licences (non modifiable)
     */
    public List<Licence> getLicences() {
        return Collections.unmodifiableList(licences);
    }
    public Licence derniereLicence() {
        if (licences.isEmpty()) {
            return null;
        }
        return licences.get(licences.size() - 1);
    }
}
