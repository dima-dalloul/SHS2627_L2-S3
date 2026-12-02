package exercise2;

public class DemoExercise {
    public static void main(String[] args){
        ListElements list = new ListElements();
        list.add(1);
        list.add(2);
        list.add(500);
        list.add(89);
        SumOperator so = new SumOperator();
        ProductOperator po = new ProductOperator();
        System.out.println("Sum: " + list.eval(so));
        System.out.println("Product: " + list.eval(po));
    }
}
