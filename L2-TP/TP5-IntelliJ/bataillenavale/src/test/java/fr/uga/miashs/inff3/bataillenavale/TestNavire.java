package fr.uga.miashs.inff3.bataillenavale;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

public class TestNavire {
    @Test
    public void testConstructeurNavire(){
        // First case : navire on the same column with 3 cells
        Navire n1 = new Navire(new Coordonnee("A1"), 4, true);
        assertEquals(0, n1.getDebut().getLigne());
        assertEquals(0, n1.getDebut().getColonne());
        assertEquals(3, n1.getFin().getLigne());
        assertEquals(0, n1.getFin().getColonne());
        assertEquals(true, n1.estVertical());
        assertNotEquals(1, n1.getNbPartiesTouchees());

        // Second case : navire on the same line with 3 cells
        Navire n2 = new Navire(new Coordonnee("A2"), 3, false);
        assertEquals(1, n2.getDebut().getLigne());
        assertEquals(0, n2.getDebut().getColonne());
        assertEquals(1, n2.getFin().getLigne());
        assertEquals(2, n2.getFin().getColonne());
        assertEquals(false, n2.estVertical());
        assertNotEquals(1, n2.getNbPartiesTouchees());

        // Third case : navire too short
        Navire n3 = new Navire(new Coordonnee("B2"), 0, false);
        assertEquals(1, n3.getDebut().getLigne());
        assertEquals(1, n3.getDebut().getColonne());
        assertEquals(1, n3.getFin().getLigne());
        assertEquals(1, n3.getFin().getColonne());
        assertEquals(false, n3.estVertical());
        assertEquals(0, n3.getNbPartiesTouchees());

        // Fourth case : navire too long
        Navire n4 = new Navire(new Coordonnee(0, 2),6, false);
        assertEquals(0, n4.getDebut().getLigne());
        assertEquals(2, n4.getDebut().getColonne());
        assertEquals(0, n4.getFin().getLigne());
        assertEquals(7, n4.getFin().getColonne());
        assertEquals(false, n4.estVertical());
        assertEquals(0, n4.getNbPartiesTouchees());

        // Fifth case : length negative
        Navire n5 = new Navire(new Coordonnee(0, 2),-6, false);
        assertEquals(0, n5.getDebut().getLigne());
        assertEquals(2, n5.getDebut().getColonne());
        assertEquals(0, n5.getFin().getLigne());
        assertEquals(2, n5.getFin().getColonne());
        assertEquals(false, n5.estVertical());
        assertEquals(0, n5.getNbPartiesTouchees());
        assertEquals(0, n5.getPartiesTouchees().length);
    }

    @Test
    public void testToString(){
        // Test ToString on a navire with no parties touchees
        Navire n1 = new Navire(new Coordonnee(0, 2), 3, false);
        assertEquals("[" + n1.getDebut().toString() + ", " + n1.getFin().toString() + ", {}]", n1.toString());

        // Test ToString on a navire with 1 partie touchée
        Navire n2 = new Navire(new Coordonnee(2, 0), 3, true);
        n2.setNbPartiesTouchees(1);
        Coordonnee coordTouchee = new Coordonnee(3,0);
        n2.setPartiesTouchees(new Coordonnee[]{coordTouchee});
        assertEquals("[" + n2.getDebut().toString() + ", " + n2.getFin().toString() + ", {" + coordTouchee.toString() + "}]", n2.toString());
    }

    @Test
    public void testContient(){
        Navire n1 = new Navire(new Coordonnee(0, 3), 3, false);
        assertEquals(false, n1.contient(new Coordonnee(0, 2)));
        assertEquals(true, n1.contient(new Coordonnee(0, 3)));
        assertEquals(true, n1.contient(new Coordonnee(0, 4)));
    }

    @Test
    /**
     * [1;10] [5;15] -> intersectionNonVide true
     * [5;15]  [1;10]-> intersectionNonVide true
     * [1;10] [12;15] -> intersectionNonVide false
     *
     * To test this, turn intersectionNonVide to public temporarily
     */
    public void testIntersectionNonVide(){
        /*
        assertEquals(true, Navire.intersectionNonVide(1, 10, 5, 15));
        assertEquals(true, Navire.intersectionNonVide(5, 15, 1, 10));
        assertEquals(false, Navire.intersectionNonVide(1, 10, 12, 15));
         */
    }

    @Test
    public void testChevauche(){
        Navire n1 = new Navire(new Coordonnee(0, 3), 3, false);
        Navire n2 = new Navire(new Coordonnee(0, 5), 3, false);
        assertEquals(true, n1.chevauche(n2));
        assertEquals(true, n2.chevauche(n1));
        Navire n3 = new Navire(new Coordonnee(0, 12), 3, false);
        assertEquals(false, n1.chevauche(n3));
    }

    @Test
    public void testTouche(){
        Navire a = new Navire(new Coordonnee("E3"),4,true);
        Navire b = new Navire(new Coordonnee("D5"),3,false);
        Navire c = new Navire(new Coordonnee("F6"),3,false);
        Navire g = new Navire(new Coordonnee("F2"),2,false);

        assertTrue(a.touche(c));
        assertTrue(c.touche(a));

        assertTrue(b.touche(c));
        assertTrue(c.touche(b));


        assertFalse(a.touche(g));
        assertFalse(g.touche(a));
    }

    @Test
    public void testEstTouche(){
        Navire a = new Navire(new Coordonnee("E3"),4,true);
        a.setPartiesTouchees(new Coordonnee[]{new Coordonnee("F3")});
        a.setNbPartiesTouchees(1);
        assertEquals(true, a.estTouche(new Coordonnee("F3")));
    }


    @Test
    public void testRecoitTirEstTouche() {
        Coordonnee c8 = new Coordonnee("C8"),
                f8 = new Coordonnee("F8"),
                c2 = new Coordonnee("C2");

        Navire e = new Navire(c8,6,false);
        for (int i=0 ; i<6 ; i++) {
            assertFalse(e.estTouche(new Coordonnee(e.getDebut().getLigne(),e.getDebut().getColonne()+i)));
        }

        assertTrue(e.recoitTir(f8));
        assertTrue(e.estTouche(f8));

        assertFalse(e.estTouche(c2));
        assertFalse(e.recoitTir(c2));
        assertFalse(e.estTouche(c2));

        // teste si on ne rempli pas le tableau avec le m tir
        for (int i =0 ; i<6 ; i++) {
            assertTrue(e.recoitTir(f8));
        }
    }


    @Test
    public void testEstCoule() {
        Coordonnee c8 = new Coordonnee("C8"),
                f8 = new Coordonnee("F8");

        Navire e = new Navire(c8 ,6,false);

        for (int i =0 ; i<6 ; i++) {
            e.recoitTir(f8);
            assertFalse(e.estCoule());
        }

        e = new Navire(c8,6,false);

        for (int i=0 ; i<6 ; i++) {
            assertFalse(e.estCoule());
            e.recoitTir(new Coordonnee(e.getDebut().getLigne(),e.getDebut().getColonne()+i));

        }
        assertTrue(e.estCoule());
    }
}
