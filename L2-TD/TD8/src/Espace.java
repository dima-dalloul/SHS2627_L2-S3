import java.util.Arrays;
import java.util.Random;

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

    /**
     * Une méthode contient(Case c) renvoyant un boolean et permettant de vérifier que c est bien
     * dans les limites de l’espace.
     */
    public boolean contient(Case c){
        // Version 1
        if((c.getAbcisse() < largeur) && (c.getOrdonnee() < hauteur))
            return true;
        else
            return false;

        // Version 2 compacte
        // return ((c.getAbcisse() < largeur) && (c.getOrdonnee() < hauteur));
    }

    /**
     * Une méthode caseOccupee(Case c) renvoyant un boolean et permettant de vérifier que c est
     * occupée (par l’une des chenilles présentes dans l’espace qui peuvent aider à déterminer la réponse)
     */
    public boolean caseOccupee(Case c){
        if(nbChenilles > 0){
            for(int i = 0; i < nbChenilles; i++)
                if(chenillespresentes[i].estSur(c))
                    return true;
            return false;
        }
        else
            return false;
    }

    /**
     * Une méthode caseAuHasard() retournant une case prise au hasard dans l’espace.
     * @return
     */
    public Case caseAuHasard(){
        Random r = new Random();

        return new Case(
                r.nextInt(largeur),
                r.nextInt(hauteur)
        );
    }

    /**
     * Une méthode caseLibreAuHasard() retournant une case non occupée prise au hasard dans
     * l’espace
     */
    public Case caseLibreAuHasard(){
        // Version 1: je refais tout
        /*
        Random r = new Random();
        while(true) {
            Case c = new Case(r.nextInt(largeur), r.nextInt(hauteur));
            if (!caseOccupee(c))
                return c;
        }
        */

        // Version 2 : je réutilise les méthodes réalisées auparavant
        Case c = caseAuHasard();
        while(true){
            if(!caseOccupee(c))
                return c;
            else
                c = caseAuHasard();
        }
    }

    /**
     * Une méthode toString() retournant dans une String la représentation textuelle de l’espace sur
     * plusieurs lignes. Les cases vides y sont dénotées par des ‘.’ et les cases occupées par une
     * Chenille par des lettres (une majuscule pour la tête de la chenille et des minuscules pour le reste
     * du corps). Voici un exemple d’affichage d’une String résultant de cette méthode pour un espace
     * contenant 2 Chenille (la première est dénotée par des ‘a’ et la deuxième par des ‘b’).
     * ......B
     * ..A...b
     * ..a...b
     * ..aa..b
     * .......
     */
    public String toString(){
        // On remplit le String d'affichage avec '.'
        char[][] tabChar=new char[hauteur][largeur];
        for (int i=0 ; i < hauteur ; i++) {
            Arrays.fill(tabChar[i],'.');
        }

        // On affiche chaque chenille
        for (int i=0 ; i<nbChenilles ; i++) {
            Case[] cases = chenilles[i].getCases();
            if (cases.length>0) {
                tabChar[cases[0].getOrdonnee()][cases[0].getAbcisse()]=(char) ('A'+i);
            }
            for(int j=1 ; j<cases.length ; j++) {
                tabChar[cases[j].getOrdonnee()][cases[j].getAbcisse()]=(char) ('a'+i);
            }
        }
        String s = "";
        for (int i=0 ; i<tabChar.length ; i++) {
            s+=new String(tabChar[i])+"\n";
        }
        return s;
    }
}
