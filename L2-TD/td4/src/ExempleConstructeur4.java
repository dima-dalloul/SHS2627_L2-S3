class ExempleConstructeur4 {
    int a;
    int b;

    public ExempleConstructeur4() {
        a = 0;
        b = 0;
    }

    public ExempleConstructeur4(int x, int y) {
        a = y;
        b = x;
    }

    /* Le prochain constructeur n'est pas accepté par Java car considéré comme
    doublon du constructeur précédent.

    public ExempleConstructeur4(int y, int x) {
        a = y;
        b = x;
    }*/
}