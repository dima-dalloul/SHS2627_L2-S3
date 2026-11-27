package exercise2;

public class ProductOperator implements Operator{
    @Override
    public int compute(int r, int e) {
        return r * e;
    }
}
