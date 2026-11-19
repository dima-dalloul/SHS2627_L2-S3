package lancementExceptions;

public class PersonneDemo {
    public static void main(String[] args) {
        try {
            Personne p1 = new Personne("John", "Doe", 25);
            Personne p2 = new Personne("Jane", "Doe", 27);
            Personne p3 = new Personne("Lili", "Doe", -5);
        }catch (RuntimeException e){
            System.err.println(e.getMessage());
        }
    }
}
