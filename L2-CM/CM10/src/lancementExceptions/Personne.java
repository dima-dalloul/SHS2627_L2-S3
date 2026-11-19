package lancementExceptions;

public class Personne  {
    private String prenom;
    private String nom;
    private int age;

    public Personne(String p , String n, int a) {
        nom=n;
        prenom=p;
        if(a < 0){
            throw new RuntimeException();
        } else {
            age=a;
        }
    }
    public String toString() {
        return "Je m'apelle "+nom+" "+prenom+" et j'ai "+age+" ans";
    }
}
