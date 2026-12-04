package designpatterns;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class BasicObserver implements PropertyChangeListener {
    private BoundedInteger observedModel;
    private String name;

    public BasicObserver(BoundedInteger model, String name) {
        this.observedModel=model;
        this.name=name;
        model.addPropertyChangeListener(this);
    }

    public void propertyChange(PropertyChangeEvent event) {
        if (event.getSource() == observedModel) {
            System.out.println("I am observer " + name + ". I have been notified of this change:");
            System.out.println("\t" + event.getPropertyName() + ": " + event.getOldValue() + " -> " + event.getNewValue());
        }
    }
}