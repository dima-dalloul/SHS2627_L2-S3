/**
 * Une instance de la classe Case permet de repérer une case dans un espace. Chacune de ces instances est
 * représentée à l’aide de 2 attributs d’instance de type int correspondant respectivement à l’abscisse et
 * l’ordonnée de la case concernée.
 */
public class Case {
    //------------------------------- Attributes -------------------------------//
    private int x;      // Abcisse
    private int y;      // Ordonnée

    //------------------------------- Constructor -------------------------------//
    /**
     * Un constructeur prenant en paramètres 2 int correspondant à l’abscisse et l’ordonnée.
     */
    public Case(int abs, int ord){
        this.x = abs;
        this.y = ord;
    }


    //------------------------------- Getters -------------------------------//
    /**
     * Deux accesseurs en lecture permettant d’obtenir respectivement la valeur de l’abscisse et de
     * l’ordonnée.
     */
    public int getAbcisse(){
        return x;
    }

    public int getOrdonnee(){
        return y;
    }

    //------------------------------- Methods -------------------------------//
    /**
     * dans un espace les cases sont indicées de gauche à droite et de haut en bas
     *          .       (x, y-1)      .
     *      (x-1, y)     (x,y)       (x+1, y)
     *          .       (x, y+1)       .
     */
    /**
     * North cell
     * @return North cell
     */
    public Case north(){
        return new Case(x, y-1);
    }

    /**
     * East cell
     * @return East cell
     */
    public Case east(){
        return new Case(x+1, y);
    }

    /**
     * South cell
     * @return South cell
     */
    public Case south(){
        return new Case(x, y+1);
    }

    /**
     * West cell
     * @return West cell
     */
    public Case west(){
        return new Case(x-1, y);
    }

    /**
     * Une méthode voisines() renvoyant un tableau de 4 Case correspondant aux 4 cases voisines.
     */
    public Case[] voisines(){
        // Version 1 : specifically provide the 4 neighboring cases
        return new Case[]{new Case(x, y-1), new Case(x+1, y),new Case(x, y+1),new Case(x-1, y)};

        // Version 2 : use the already created methods
        //return new Case[]{north(), east(), south(), west()};
    }

    /**
     * Une méthode equals(Object o) renvoyant un boolean et permettant de verifier que o est
     * équivalent à la case courante.
     */
    public boolean equals(Object o){
        // Version 1 : expanded version
        /*
        if(o instanceof Case){
            Case c = (Case) o;
            if((this.x == c.getAbcisse()) && (this.y == c.getOrdonnee())){
                return true;
            }
            else return false;
        } else {
            return false;
        }
        */

        // Version 2 : compact version
        if(o instanceof Case){
            return ( (this.x == ((Case) o).getAbcisse()) && (this.y == ((Case) o).getOrdonnee()));
        }
        return false;
    }

    /**
     * Une méthode toString() renvoyant dans une String la représentation textuelle de la case
     * courante. Par exemple, le résultat pour la case d’abscisse 2 et d’ordonnée 4 est "(2, 4)".
     */
    public String toString(){
        return "(" + x + ", " + y + ")";
    }
}
