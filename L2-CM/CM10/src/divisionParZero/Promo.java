package divisionParZero;

public class Promo {
    private static Etudiant [] etudiants;

    public static double moyennePromo() {
        double somme=1;
        double resultat = 0;

        try{
            for (Etudiant e : etudiants) {
                somme+=e.moyenne();
            }
            return somme/etudiants.length;
        } catch (NullPointerException e){
            System.err.println("Erreur : tableau d'étudiants vide");
            System.err.println("Il faut initialiser le tableau d'étudiants");
            System.err.println("La prochaine fois il faut anticiper ça");
        } catch(Exception e){
            System.err.println("Erreur ");
        }
        return resultat;
    }

    public static void main(String[] args) {
        System.out.println(moyennePromo());
    }

}
