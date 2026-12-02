public class ProgrammePrincipal {
    /**
     * Ecrire un programme principal créant un espace 10x7 dans lequel on place 2 chenilles de taille 5 et 9 et qui
     * leur fait effectuer 20 déplacements chacune en affichant leur progression sur la console
     */
    public static void main(String[] args){
        Espace e = new Espace(10, 7);
        Chenille c1 = new Chenille(e, 5);
        Chenille c2 = new Chenille(e, 9);

        for(int i = 0; i < 20; i++){
            c1.avance();
            c2.avance();
            System.out.println(e);
        }
    }
}

