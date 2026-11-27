package exercise1;

public class ListProduct extends AbstractList{
    public int eval() {
        int result = 1;
        for (int i = 0; i < size; i++)
            result *= elements[i];
        return result;
    }
}
