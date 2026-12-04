package designpatterns;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class ObserverLowerBoundChange implements PropertyChangeListener {
    private BoundedInteger observedModel;

    public ObserverLowerBoundChange(BoundedInteger model) {
        this.observedModel = model;
        model.addPropertyChangeListener(BoundedInteger.LOWER_BOUND_PROPERTY, this);
    }

    public void propertyChange(PropertyChangeEvent event) {
        if (event.getSource() == observedModel) {
            System.out.println("Lower bound changed: " + event.getOldValue() + " -> " + event.getNewValue());
        }
    }
}