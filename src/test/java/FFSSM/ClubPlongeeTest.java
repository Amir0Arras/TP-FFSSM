package FFSSM;


import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.Set;

import org.junit.jupiter.api.Test;

public class ClubPlongeeTest {

    @Test
    public void testLicenceEstValideBoundaries() {
        Plongeur p = new Plongeur("Plongeur A");
        Club club = new Club(null, "ClubTest");
        LocalDate delivrance = LocalDate.of(2020, 1, 1);
        Licence l = new Licence(p, "L1", delivrance, club);
        p.ajouteLicence(l);

        assertTrue(l.estValide(delivrance), "La licence doit être valide le jour de délivrance");
        assertTrue(l.estValide(delivrance.plusYears(1)), "La licence doit être valide exactement un an après la délivrance");
        assertFalse(l.estValide(delivrance.minusDays(1)), "La licence ne doit pas être valide avant la délivrance");
        assertFalse(l.estValide(delivrance.plusYears(1).plusDays(1)), "La licence ne doit pas être valide après la date de fin");
    }

    @Test
    public void testPlongeeConformeEtNonConforme() {
        // Setup
        Plongeur pValide = new Plongeur("Valide");
        Plongeur pNonValide = new Plongeur("NonValide");
        Club club = new Club(null, "ClubTest");
        LocalDate datePlongee = LocalDate.of(2020, 6, 1);

        Licence lValide = new Licence(pValide, "L-VAL", LocalDate.of(2020, 1, 1), club);
        pValide.ajouteLicence(lValide);

        Site site = new Site("SiteTest", "Details");
        DiplomeDeMoniteur mon = new DiplomeDeMoniteur(new Plongeur("Moniteur"), 1);

        Plongee plongee = new Plongee(site, mon, datePlongee, 30, 60);
        plongee.ajouteParticipant(pValide);
        assertTrue(plongee.estConforme(), "La plongée doit être conforme si le participant a une licence valide");

        plongee.ajouteParticipant(pNonValide);
        assertFalse(plongee.estConforme(), "La plongée doit être non conforme si un participant n'a pas de licence valide");
    }

    @Test
    public void testClubPlongeesNonConformesEtOrganisePlongee() {
        Club club = new Club(null, "ClubTest");
        Site site = new Site("Site1", "Details");
        DiplomeDeMoniteur mon = new DiplomeDeMoniteur(new Plongeur("Moniteur"), 1);
        LocalDate date = LocalDate.of(2020, 6, 1);

        Plongee pConforme = new Plongee(site, mon, date, 20, 30);
        Plongee pNonConforme = new Plongee(site, mon, date, 10, 20);

        Plongeur pValid = new Plongeur("Good");
        Licence l = new Licence(pValid, "L1", LocalDate.of(2020, 1, 1), club);
        pValid.ajouteLicence(l);
        pConforme.ajouteParticipant(pValid);

        Plongeur pNoLic = new Plongeur("NoLic");
        pNonConforme.ajouteParticipant(pNoLic);

        club.organisePlongee(pConforme);
        club.organisePlongee(pNonConforme);

        Set<Plongee> nonConf = club.plongeesNonConformes();
        assertTrue(nonConf.contains(pNonConforme), "La liste doit contenir la plongée non conforme");
        assertFalse(nonConf.contains(pConforme), "La liste ne doit pas contenir la plongée conforme");

        // assert that organising a null plongee throws
        assertThrows(IllegalArgumentException.class, () -> club.organisePlongee(null));
    }

    @Test
    public void testDiplomeDeMoniteurEmploisEtEmployeurActuel() {
        Plongeur possesseur = new Plongeur("MoniteurX");
        DiplomeDeMoniteur mon = new DiplomeDeMoniteur(possesseur, 42);

        Club c1 = new Club(mon, "Club A");
        Club c2 = new Club(mon, "Club B");

        // no employer initially
        assertNull(mon.employeurActuel(), "Aucun employeur initialement");

        LocalDate debut1 = LocalDate.of(2020, 3, 1);
        mon.nouvelleEmbauche(c1, debut1);
        assertEquals(c1, mon.employeurActuel(), "L'employeur actuel doit être c1 après la première embauche");

        LocalDate debut2 = LocalDate.of(2021, 4, 1);
        mon.nouvelleEmbauche(c2, debut2);
        assertEquals(c2, mon.employeurActuel(), "L'employeur actuel doit être c2 après la deuxième embauche");

        // emplois list should have two entries and the first one should be closed (fin set)
        assertEquals(2, mon.emplois().size(), "Doit contenir deux embauches");
        Embauche e1 = mon.emplois().get(0);
        Embauche e2 = mon.emplois().get(1);
        assertEquals(debut2, e1.getFin(), "La fin de la première embauche doit être la date de début de la suivante");
        assertNull(e2.getFin(), "La seconde embauche en cours doit avoir une fin nulle");
        assertEquals(c1, e1.getEmployeur(), "Employeur de la première embauche doit être c1");
        assertEquals(mon, e1.getEmploye(), "Employé enregistré doit être le moniteur");
    }

    @Test
    public void testPlongeurLicencesAndDerniereLicence() {
        Plongeur p = new Plongeur("Diver");
        Club club = new Club(null, "ClubT");
        Licence l1 = new Licence(p, "001", LocalDate.of(2019, 1, 1), club);
        Licence l2 = new Licence(p, "002", LocalDate.of(2021, 2, 1), club);
        p.ajouteLicence(l1);
        p.ajouteLicence(l2);

        assertEquals(2, p.getLicences().size(), "Doit contenir deux licences");
        assertEquals(l2, p.derniereLicence(), "La dernière licence doit être la plus récemment ajoutée");
    }
}
