package designpatterns;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class ObserverCurrentValueChange implements PropertyChangeListener {
    private BoundedInteger observedModel;

    public ObserverCurrentValueChange(BoundedInteger model) {
        this.observedModel=model;
        model.addPropertyChangeListener(BoundedInteger.CURRENT_VALUE_PROPERTY, this);
    }

    public void propertyChange(PropertyChangeEvent event) {
        if (event.getSource() == observedModel) {
            System.out.println("Current value changed: " + event.getOldValue() + " -> " + event.getNewValue());
        }
    }
}