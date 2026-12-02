public class Case {
    private int abcisse;
    private int ordonnee;

    /**
     * Un constructeur prenant en paramètres 2 int correspondant à l’abscisse et l’ordonnée.
     * @param abcisse
     * @param ordonnee
     */
    public Case(int abcisse, int ordonnee){
        this.abcisse = abcisse;
        this.ordonnee = ordonnee;
    }

    /**
     * Deux accesseurs en lecture permettant d’obtenir respectivement la valeur de l’abscisse et de l’ordonnée.
     * @return abcisse
     */
    public int getAbcisse(){
        return abcisse;
    }

    /**
     * Deux accesseurs en lecture permettant d’obtenir respectivement la valeur de l’abscisse et de l’ordonnée.
     * @return ordonnee
     */
    public int getOrdonnee(){
        return ordonnee;
    }

    /**
     * Quatre méthodes est(), nord(), ouest(), sud() renvoyant chacune une Case et permettant
     * d’obtenir la case voisine située à l’est, au nord, à l’ouest ou au sud sachant que dans un espace les
     * cases sont indicées de gauche à droite et de haut en bas.
     *                      (x, y-1)
     *      (x-1, y)        (x, y)      (x+1, y)
     *                      (x, y+1)
     */
    public Case nord(){
        return new Case(abcisse, ordonnee-1);
    }
    public Case est(){
        return new Case(abcisse+1, ordonnee);
    }
    public Case ouest(){
        return new Case(abcisse-1, ordonnee);
    }
    public Case sud(){
        return new Case(abcisse, ordonnee+1);
    }

    /**
     * Une méthode voisines() renvoyant un tableau de 4 Case correspondant aux 4 cases voisines.
     *                      (x, y-1)
     *      (x-1, y)        (x, y)      (x+1, y)
     *                      (x, y+1)
     */
    public Case[] voisines(){
        // Version 1
        return new Case[]{nord(), est(), sud(), ouest()};

        // Version 2, équivalente à la version 1
        /*
        return new Case[]{new Case(abcisse, ordonnee-1),
                new Case(abcisse+1, ordonnee),
                new Case(abcisse, ordonnee+1),
                new Case(abcisse-1, ordonnee)
        };
        */
    }

    /**
     * Une méthode equals(Object o) renvoyant un boolean et permettant de verifier que o est
     * équivalent à la case courante.
     */
    public boolean equals(Object o){
        // Version 1
        /*
        if(o instanceof Case){
            Case c = (Case) o;
            if(c.getAbcisse() == abcisse && c.getOrdonnee() == ordonnee)
                return true;
            else
                return false;
        }
        else
            return false;
         */

        // Version 2 : équivalente à la première mais en mode compact
        return (
                (o instanceof Case) &&
                        ((Case) o).getAbcisse() == abcisse &&
                        ((Case) o).getOrdonnee() == ordonnee
                );
    }

    /**
     * Une méthode toString() renvoyant dans une String la représentation textuelle de la case
     * courante. Par exemple, le résultat pour la case d’abscisse 2 et d’ordonnée 4 est "(2, 4)"
     */
    public String toString(){
        return "(" + abcisse + ", " + ordonnee + ")";
    }
}
