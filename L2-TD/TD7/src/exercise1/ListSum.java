package exercise1;

public class ListSum extends AbstractList{
    public int eval() {
        int result = 0;
        for (int i = 0; i < size; i++)
            result += elements[i];
        return result;
    }
}
