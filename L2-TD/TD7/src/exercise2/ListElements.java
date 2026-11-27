package exercise2;

import java.util.Arrays;

public class ListElements {
    private int[] elements;
    private int size;
    private int increment;

    public ListElements() {
        this(10,10);
    }

    public ListElements(int initialSize, int increment) {
        elements = new int[initialSize];
        this.increment=increment;
        size=0;
    }

    public void add(int value) {
        if (elements.length==size) {
            elements = Arrays.copyOf(elements, elements.length+increment);
        }
        elements[size] = value;
        size++;
    }

    public int eval(Operator operatorToBeApplied) {
        int result;

        // we initialize the result based on the operator type
        if(operatorToBeApplied instanceof SumOperator)
            result = 0;
        else
            result = 1;

        // We compute the result based on the operator type
        for (int i = 0; i < size; i++)
            result = operatorToBeApplied.compute(result, elements[i]);

        // We return the result
        return result;
    }

}
