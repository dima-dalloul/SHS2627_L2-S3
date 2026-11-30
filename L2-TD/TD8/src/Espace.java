import java.util.Arrays;

/**
 * Une instance de la classe Espace représente un espace rectangulaire de cases. La case de coordonnées (0,
 * 0) se situe en haut à gauche de cet espace et toutes les cases de l’espace ont des coordonnées positives.
 */
public class Espace {
    //------------------------------- Attributes -------------------------------//
    private int largeur;        // (en nombre de cases)
    private int hauteur;        // (en nombre de cases)
    private Chenille[] chenillespresentes; //un tableau de Chenille destiné à accueillir les Chenille présentes sur l’espace
    private int nbChenilles;    // le nombre effectif de Chenille actuellement présentes sur l’espace

    //------------------------------- Constructors -------------------------------//
    /**
     * No parameters => Espace 10x10 to be created
     * Le tableau des Chenille doit pouvoir accueillir 5 Chenille, aucune n’est initialement présente sur l’espace.
     */
    public Espace(){
        this.largeur = 10;
        this.hauteur = 10;
        chenillespresentes = new Chenille[5];
        nbChenilles = 0;
    }

    /**
     * si l’un d’eux est omis (soit largeur, soit hauteur), on considère un espace carré
     * Le tableau des Chenille doit pouvoir accueillir 5 Chenille, aucune n’est initialement présente sur l’espace.
     * @param a largeur et hauteur, car espace carré
     */
    public Espace(int a){
        this.largeur = a;
        this.hauteur = a;
        this.chenillespresentes = new Chenille[5];
        this.nbChenilles = 0;
    }

    /**
     * les deux paramètres correspondent à la largeur et la hauteur de l’espace
     * Le tableau des Chenille doit pouvoir accueillir 5 Chenille, aucune n’est initialement présente sur l’espace.
     * @param a largeur
     * @param b hauteur
     */
    public Espace(int a, int b){
        this.largeur = a;
        this.hauteur = b;
        this.chenillespresentes = new Chenille[5];
        this.nbChenilles = 0;
    }

    //------------------------------- Methods -------------------------------//
    /**
     * Une méthode sans retour addChenille(Chenille c) ajoutant c à l’espace. On suppose que cet
     * ajout peut se faire sans problèmes (c ne chevauche pas une chenille déjà présente dans l’espace).
     * S’il n’y a plus de place dans le tableau des chenilles présentes, on le réalloue avec 5 éléments
     * supplémentaires.
     */
    public void addChenille(Chenille c){
        if(nbChenilles == chenillespresentes.length){
            chenillespresentes = Arrays.copyOf(chenillespresentes, chenillespresentes.length + 5);
        }

        chenillespresentes[nbChenilles] = c;
        nbChenilles++;
    }
}

/** ,
 * •
 * • Une méthode contient(Case c) renvoyant un boolean et permettant de vérifier que c est bien
 * dans les limites de l’espace.
 * • Une méthode caseOccupee(Case c) renvoyant un boolean et permettant de vérifier que c est
 * occupée (par l’une des chenilles présentes dans l’espace qui peuvent aider à déterminer la réponse).
 * • Une méthode caseAuHasard() retournant une case prise au hasard dans l’espace.
 * • Une méthode caseLibreAuHasard() retournant une case non occupée prise au hasard dans
 * l’espace.
 */