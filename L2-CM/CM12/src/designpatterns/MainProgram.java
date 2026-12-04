package designpatterns;

public class MainProgram {
    public static void main(String[] args) {
        BoundedInteger model = new BoundedInteger(1, 0, 10);
        new ObserverCurrentValueChange(model);
        new ObserverLowerBoundChange(model);

        model.increment();
        model.setLowerBound(1);
        model.setUpperBound(11);
        model.decrement();
        model.setValue(5);
    }
}