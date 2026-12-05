package fr.uga.miashs.inff3.bataillenavale;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class TestGrilleNavale {

    @Test
    public void testGrilleNavale() {
        GrilleNavale grille = new GrilleNavale(10);
        assert(grille.getNbNavires() == 0);
        assert(grille.getTailleGrille() == 10);
        assert(grille.getNbTirsRecus() == 0);
        assert(grille.getNavires().length == 10);
    }

    @Test
    public void testAjouteNavire() {
        GrilleNavale grille = new GrilleNavale(10);
        Navire n = new Navire(new Coordonnee("D1"), 5, false);
        assert(grille.ajouteNavire(n) == true);
        assert(grille.getNbNavires() == 1);
        assert(grille.getNavires()[0] == n);
    }
}