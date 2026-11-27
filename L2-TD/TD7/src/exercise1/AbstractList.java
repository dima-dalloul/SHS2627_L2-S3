package exercise1;

import java.util.Arrays;

public abstract class AbstractList {
    protected int[] elements;
    protected int size;
    protected int increment;

    public AbstractList() {
        this(10,10);
    }

    public AbstractList(int initialSize, int increment) {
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

    public abstract int eval();
}
