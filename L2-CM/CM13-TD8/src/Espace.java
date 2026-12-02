import java.util.Arrays;
import java.util.Random;

/**
* Une instance de la classe Espace représente un espace rectangulaire de cases. La case de coordonnées (0,
 * 0) se situe en haut à gauche de cet espace et toutes les cases de l’espace ont des coordonnées positives.
 */
public class Espace {
    private int largeur;        // (en nombre de cases)
    private int hauteur;        // (en nombre de cases)
    private Chenille[] chenilles;   // un tableau de Chenille destiné à accueillir les Chenille présentes sur l’espace
    private int nbChenilles;    // nombre effectif de Chenille actuellement présentes sur l’espace

    // un espace 10x10 est initialisé
    public Espace(){
        // Version 1
        /*
        largeur = 10;
        hauteur = 10;
        chenilles = new Chenille[5];
        nbChenilles = 0;
         */

        // Version 2
        this(10);
    }

    // on considère un espace carré
    public Espace(int n){
        largeur = n;
        hauteur = n;
        chenilles = new Chenille[5];
        nbChenilles = 0;
    }

    //les deux paramètres correspondent à la largeur et la hauteur de l’espace
    public Espace(int a, int b){
        largeur = a;
        hauteur = b;
        chenilles = new Chenille[5];
        nbChenilles = 0;
    }

    /**
     * Une méthode sans retour addChenille(Chenille c) ajoutant c à l’espace. On suppose que cet
     * ajout peut se faire sans problèmes (c ne chevauche pas une chenille déjà présente dans l’espace).
     * S’il n’y a plus de place dans le tableau des chenilles présentes, on le réalloue avec 5 éléments
     * supplémentaires.
     */
    public void addChenille(Chenille c){
        // Je teste la taille du tableau
        if(nbChenilles == chenilles.length){
            // Si je suis là, c'est que je dois augmenter le tableau de chenilles
            chenilles = Arrays.copyOf(chenilles, chenilles.length + 5);
        }

        // Je stocke cette chenille dans le tableau
        chenilles[nbChenilles] = c;
        // J'augmente le nombre de chenilles présentes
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
                if(chenilles[i].estSur(c))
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
