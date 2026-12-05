package fr.uga.miashs.inff3.bataillenavale;

import java.util.Arrays;

public class Navire {
    //--------------------------- Variables ---------------------------//
    // debut est la coordonnée du début
    private Coordonnee debut;
    // fin est la coordonnée de fin du navire
    private Coordonnee fin;
    // La ligne (resp. la colonne) de la coordonnée de début est toujours inférieure ou égale à la ligne
    // (resp. la colonne) de la coordonnée de fin.

    // Le tableau partiesTouchees contient les coordonnées du navire qui sont touchées
    private Coordonnee[] partiesTouchees;

    // Le nombre de parties du navire réellement touchées.
    private int nbTouchees;

    // Orientation of my ship
    private boolean estVertical;

    //--------------------------- Constructors ---------------------------//

    /**
     * Définissez le constructeur public Navire(Coordonnee debut, int longueur, boolean estVertical).
     * Ce constructeur calculera la coordonnée de fin à partir des paramètres longueur et estVertical.
     * L'attribut partiesTouchees sera instancié et l’attribut nbTouchees initialisé à 0.
     *
     * @param debut
     * @param length
     * @param estVertical
     */
    public Navire(Coordonnee debut, int length, boolean estVertical) {
        if (length > 0) {
            this.debut = debut;
            this.estVertical = estVertical;

            if (estVertical) {
                // If it is vertical, same column & different line
                this.fin = new Coordonnee(debut.getLigne() + length - 1, debut.getColonne());
            } else {
                // If it is not vertical, same line & different column
                this.fin = new Coordonnee(debut.getLigne(), debut.getColonne() + length - 1);
            }

            this.partiesTouchees = new Coordonnee[length];
            this.nbTouchees = 0;
        } else {
            length = 0;
            this.debut = debut;
            this.fin = new Coordonnee(debut.getLigne(), debut.getColonne());
            this.estVertical = estVertical;
            this.partiesTouchees = new Coordonnee[length];
            this.nbTouchees = 0;
        }
    }

    //--------------------------- Getters and Setters ---------------------------//

    /**
     * 2.3 - Méthodes d'accès aux attributs
     * Définissez les deux méthodes getDebut(), et getFin(). Ces méthodes retournent la coordonnée
     * de début et la coordonnée de fin du navire
     */
    public Coordonnee getDebut() {
        return debut;
    }

    public void setCoordonneeDebut(Coordonnee debut) {
        this.debut = debut;
    }

    public Coordonnee getFin() {
        return fin;
    }

    public void setCoordonneeFin(Coordonnee fin) {
        this.fin = fin;
    }

    public boolean estVertical() {
        return estVertical;
    }

    public void setEstVertical(boolean estVertical) {
        this.estVertical = estVertical;
    }

    public int getNbPartiesTouchees() {
        return nbTouchees;
    }

    public void setNbPartiesTouchees(int nbTouchees) {
        this.nbTouchees = nbTouchees;
    }

    public Coordonnee[] getPartiesTouchees() {
        return partiesTouchees;
    }

    public void setPartiesTouchees(Coordonnee[] partiesTouchees) {
        this.partiesTouchees = partiesTouchees;
    }


    //--------------------------- Methods ---------------------------//

    /**
     * 2.2- Méthode toString()
     * Réalisez la méthode public String toString()qui affichera une représentation textuelle d’un
     * navire, .i.e. sa cordonnée de début, celle de fin ainsi que les coordonnées touchées.
     *
     * @return
     */
    public String toString() {
        String s = "[";
        s += debut.toString() + ", ";
        s += fin.toString() + ", ";
        s += "{";
        if (nbTouchees > 0) {
            for (int i = 0; i < partiesTouchees.length; i++) {
                s += partiesTouchees[i].toString();
                if (i != partiesTouchees.length - 1) {
                    s += ", ";
                }
            }
        }
        s += "}";
        s += "]";
        return s;
    }

    /**
     * 2.4- Méthode contient(...)
     * Définissez la méthode public boolean contient(Coordonnee c). Cette méthode retourne
     * true si la coordonnée passée en paramètre est contenue dans le navire.
     */
    public boolean contient(Coordonnee c) {
        // We check if the coordinate is equal to the beginning or the end of the ship
        if (debut.equals(c) || fin.equals(c)) {
            return true;
        }
        // Then we test if the coordinate is in the ship
        else if (estVertical) {
            // If the ship is vertical, we check if the coordinate is in the ship by checking if the coordinate is on the same column but between
            // the line of the beginning and the line of the end
            if (debut.getColonne() == c.getColonne() &&
                    c.getLigne() >= debut.getLigne() && c.getLigne() <= fin.getLigne()
            ) {
                return true;
            }
            // If the ship is horizontal, we check if the coordinate is in the ship by checking if the coordinate is on the same line but between
            // the column of the beginning and the column of the end
        } else if (debut.getLigne() == c.getLigne() &&
                c.getColonne() >= debut.getColonne() && c.getColonne() <= fin.getColonne()
        ) {
            return true;
        }
        return false;
    }

    /**
     * 2.5- Méthode statique intersectionNonVide(…)
     * * Définissez la méthode private static boolean intersectionNonVide(int d1, int
     * * f1, int d2, int f2). Cette méthode retourne true ssi les intervalles [d1; f1] et [d2;
     * * f2] ont une intersection non vide. Cette méthode sera utile pour les deux méthodes suivantes.
     * <p>
     * [d1;f1] [d2;f2]
     * [1;10] [5;15] -> intersectionNonVide true
     * [5;15]  [1;10]-> intersectionNonVide true
     * [1;10] [12;15] -> intersectionNonVide false
     */
    private static boolean intersectionNonVide(int d1, int f1, int d2, int f2) {
        return (d1 <= f2 && d2 <= f1);
    }

    /**
     * 2.6- Méthode chevauche(…)
     * Définissez la méthode public boolean chevauche(Navire n). Cette méthode retourne true
     * si le navire chevauche le navire passé en paramètre. Pour qu’un navire chevauche un autre navire, il
     * faut que les intervalles formés par les coordonnées de début de fin s’intersectent à la fois au
     * horizontalement (intervalles des abscisses) et verticalement (intervalles des ordonnées).
     */
    public boolean chevauche(Navire n) {
        return  // les navires doivent partager au moins une ligne
                (debut.getLigne() <= n.fin.getLigne() && n.debut.getLigne() <= fin.getLigne()) &&
                        // et au moins une colonne
                        (debut.getColonne() <= n.fin.getColonne() && n.debut.getColonne() <= fin.getColonne());
    }

    /**
     * 2.7- Méthode touche(…)
     * * Définissez la méthode public boolean touche(Navire n). Cette méthode retourne true si
     * * le navire touche le navire passé en paramètre (on considère que deux navires adjacents au niveau de
     * * la diagonale ne se touchent pas). Pour que deux navires se touchent il faut que les deux navires
     * * s’intersectent sur l’une des dimensions (horizontalement ou verticalement) et qu’ils se touchent sur
     * * l’autre dimension.
     */
    public boolean touche(Navire n) {
        return (
                // la ligne de fin d'un des navires touche la ligne de début de l'autre
                (debut.getLigne() == n.fin.getLigne() + 1 || fin.getLigne() == n.debut.getLigne() - 1) &&
                        // et ils partagent au moins une colonne en commun
                        (debut.getColonne() <= n.fin.getColonne() && n.debut.getColonne() <= fin.getColonne())
        )
                || //OU
                (
                        // la colonne de fin d'un des navires touche la colonne de début de l'autre
                        (debut.getColonne() == n.fin.getColonne() + 1 || n.debut.getColonne() == fin.getColonne() + 1) &&
                                // et ils partagent au moins une ligne en commun
                                (debut.getLigne() <= n.fin.getLigne() && n.debut.getLigne() <= fin.getLigne())
                );
    }

    /**
     * 2.8- Méthode estTouche(…)
     * * Définissez la méthode public boolean estTouche(Coordonnee c). Cette méthode retourne
     * * true si la coordonnée c est contenue dans partiesTouchees , false sinon.
     */
    public boolean estTouche(Coordonnee c) {
        if (nbTouchees != 0) {
            for (int i = 0; i < nbTouchees; i++) {
                if (partiesTouchees[i].equals(c))
                    return true;
            }
        }
        return false;
    }

    /**
     * 2.9- Méthode recoitTir(…)
     * * Définissez la méthode public boolean recoitTir(Coordonnee c). Cette méthode retourne
     * * true si le tir de coordonnée c touche le navire. L'attribut partiesTouchees et nbTouchees
     * * seront mis à jour si la coordonnée c touche le navire et si elle n'est pas déjà présente dans le tableau.
     */
    public boolean recoitTir(Coordonnee c) {
        if (contient(c)) {
            // Si le navire est déjà touché sur cette coordonnee
            // on retourne true mais on ne rajoute pas cette coordonnee dans le tableau partiesTouchees
            if (estTouche(c)) return true;
            partiesTouchees[nbTouchees] = c;
            nbTouchees++;
            return true;
        }
        return false;
    }

    /**
     * Méthodes estTouche() et estCoule()
     * Définir les méthodes public boolean estTouche() et public boolean estCoule().
     * La méthode estTouche() retourne true si le navire a été touché au moins une fois.
     */
    public boolean estTouche(){
        return (nbTouchees > 0);
    }

    public boolean estCoule(){
        return (nbTouchees == partiesTouchees.length);
    }
}