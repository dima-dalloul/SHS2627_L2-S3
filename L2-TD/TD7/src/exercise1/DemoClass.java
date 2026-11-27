package exercise1;

public class DemoClass {
    public static void main(String[] args){
        ListSum listSum = new ListSum();
        listSum.add(1);
        listSum.add(2);
        listSum.add(3);
        System.out.println(listSum.eval());

        ListProduct listProduct = new ListProduct();
        listProduct.add(1);
        listProduct.add(2);
        listProduct.add(3);
        System.out.println(listProduct.eval());
    }
}
