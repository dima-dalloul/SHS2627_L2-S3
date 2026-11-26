public class ExempleConstructeur3 {
    private String s1;
    private String s2;

    public ExempleConstructeur3(String s1, String s2) {
        this.s1 = s1;
        s2 = s2;
    }

    public String toString() {
        return "(" + s1 + "," + s2 + ")";
    }

    public static void main(String[] args) {
        ExempleConstructeur3 ex = new ExempleConstructeur3("a", "b");
        System.out.println(ex);
    }
}