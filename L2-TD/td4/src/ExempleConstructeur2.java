public class ExempleConstructeur2 {
    private int a=1;
    public ExempleConstructeur2() {
        this(2);
    }
    public ExempleConstructeur2(int x) {
        a=3;
    }
    public String toString() {
        return String.valueOf(a);
    }
    public static void main(String[] args) {
        ExempleConstructeur2 c = new ExempleConstructeur2();
        System.out.println(c.toString());
        // idem que System.out.println(c)
    }
}