class ExempleConstructeur1 {
    int a;
    double b;

    public ExempleConstructeur1() {
        a = 0;
        b = 0;
    }

    public ExempleConstructeur1(double x, int y) {
        a = y;
        b = x;
    }

    public ExempleConstructeur1(int x, double y) {
        a = x;
        b = y;
    }

    public String toString() {
        return "(" + a + "," + b + ")";
    }

    public static void main(String[] args) {
        ExempleConstructeur1 b = new ExempleConstructeur1(1, 2.0);
        System.out.println(b.toString());
    }
}