import java.util.Arrays;

public class Chenille {
    private Case[] cases;       // un tableau de Case correspondant aux cases qu’elle occupe dans un espace, le
                                // premier élément de ce tableau correspondant à la position de la tête de la chenille
    private Espace espace;      // espace pour lequel la chenille a été créée
    private int taille;         // taille de la chenille


    /**
     *Un constructeur prenant un paramètre de type Espace,
     * un autre prenant 2 paramètres de types int et Espace
     * un autre prenant 3 paramètres de type Case, int et Espace
     *
     * l’Espace donné est celui pour lequel la chenille est créée, l’int donné correspond à la taille adulte (s’il est omis, on
     * prend 10 par défaut) et la Case donnée correspond à la position de la tête de la chenille (si elle est
     * omise, on prend une case libre au hasard dans l’espace). Si la position de la tête est incorrecte vis-à-
     * vis de l’espace donné, une exception doit être levée. A sa création, une chenille se limite à une tête,
     * elle grandit d’une case à chaque déplacement jusqu’à obtenir sa taille adulte qu’elle ne peut en aucun
     * cas dépasser.
     * @param e
     */
    public Chenille(Espace e) {
        this(e,10);
    }

    public Chenille(Espace e, int t) {
        this(e.caseLibreAuHasard(),e,t);
    }

    public Chenille(Case tete, Espace e, int t) {
        cases = new Case[t];
        espace=e;
        if (!espace.contient(tete)) {
            throw new RuntimeException("Position de la tête invalide "+tete );
        }
        else if (espace.caseOccupee(tete)) {
            throw new RuntimeException("Case déjà occupée "+tete );
        }
        cases[0] = tete;
        taille=1;
        espace.addChenille(this);

    }

    /**
     * Une méthode estSur(Case c) renvoyant un boolean et permettant de vérifier si la chenille occupe
     * la case c
     * @param c
     * @return
     */
    public boolean estSur(Case c) {
        for (int i=0 ; i<taille ; i++) {
            if (cases[i].equals(c)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Une méthode getCases() renvoyant un tableau des Case effectivement occupée par la chenille.
     * @return
     */
    public Case[] getCases() {
        return Arrays.copyOf(cases, taille);
    }

    /**
     * Une méthode sans retour avance() faisant avancer la chenille au hasard vers l’une des cases libres
     * voisines de sa tête et la faisant grandir si elle n’a pas encore atteint sa taille adulte. Si la chenille n’a
     * pas de possibilité de mouvement (toutes les cases voisines de la tête sont occupées), une exception
     * est levée.
     */
    public void avance() {
        Case[] choix = cases[0].voisines();
        int idxHasard = (int) (Math.random()*4);
        for (int i=1; (!espace.contient(choix[idxHasard])) || espace.caseOccupee(choix[idxHasard]);i++) {
            if (i>=4) {
                throw new RuntimeException("Plus de case libre autour, la chenille est bloquée!!!");
            }
            idxHasard = (idxHasard+1)%4;
        }
        if(taille==cases.length) {
            taille--;
        }
        for (int i=taille ; i>0 ; i--) {
            cases[i]=cases[i-1];
        }
        taille++;
        cases[0]=choix[idxHasard];

    }

    /**
     * Une méthode toString() renvoyant dans une String la représentation textuelle d’une chenille.
     * Par exemple, pour la chenille A de l’exemple ci-dessous, si sa taille maximale est 5, on obtient
     * "Chenille(4/5):[(2, 1), (2, 2), (2, 3), (3, 3)]". Si elle avance au nord, on obtient
     * ensuite "Chenille(5/5):[(2, 0), (2, 1), (2, 2), (2, 3),
     * (3, 3)]". Et si elle avance encore à l’ouest, on obtient ensuite "Chenille(5/5):[(1, 0), (2,
     * 0), (2, 1), (2, 2), (2, 3)]"
     * @return
     */
    public String toString() {
        String s = "Chenille("+taille+"/"+cases.length+") : [";
        s+=cases[0];
        for (int i=1 ; i<taille ; i++) {
            s+=","+cases[i];
        }
        return s+"]";
    }
}