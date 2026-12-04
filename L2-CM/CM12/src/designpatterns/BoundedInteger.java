package designpatterns;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class BoundedInteger {
    public static final String CURRENT_VALUE_PROPERTY = "currentValue";
    public static final String LOWER_BOUND_PROPERTY = "lowerBound";
    public static final String UPPER_BOUND_PROPERTY = "upperBound";

    private int lowerBound;
    private int upperBound;
    private int currentValue;
    private final PropertyChangeSupport propertyChangeSupport = new PropertyChangeSupport(this);

    public BoundedInteger(int currentVal, int min, int max) {
        lowerBound = min;
        upperBound = max;
        currentValue = currentVal;
    }

    public int increment() {
        if(currentValue<upperBound) {
            setCurrentValue(currentValue + 1);
        }
        return currentValue;
    }

    public int decrement() {
        if (currentValue > lowerBound) {
            setCurrentValue(currentValue - 1);
        }
        return currentValue;
    }

    public void setValue(int newVal) {
        if (newVal >= lowerBound && newVal <= upperBound) {
            setCurrentValue(newVal);
        }
    }

    public void setUpperBound(int newMax) {
        int oldUpperBound = upperBound;
        upperBound = newMax;
        propertyChangeSupport.firePropertyChange(UPPER_BOUND_PROPERTY, oldUpperBound, newMax);
    }

    public void setLowerBound(int newMin) {
        int oldLowerBound = lowerBound;
        lowerBound = newMin;
        propertyChangeSupport.firePropertyChange(LOWER_BOUND_PROPERTY, oldLowerBound, newMin);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        propertyChangeSupport.addPropertyChangeListener(listener);
    }

    public void addPropertyChangeListener(String propertyName, PropertyChangeListener listener) {
        propertyChangeSupport.addPropertyChangeListener(propertyName, listener);
    }

    public void removePropertyChangeListener(PropertyChangeListener listener) {
        propertyChangeSupport.removePropertyChangeListener(listener);
    }

    public void removePropertyChangeListener(String propertyName, PropertyChangeListener listener) {
        propertyChangeSupport.removePropertyChangeListener(propertyName, listener);
    }

    private void setCurrentValue(int newValue) {
        int oldValue = currentValue;
        currentValue = newValue;
        propertyChangeSupport.firePropertyChange(CURRENT_VALUE_PROPERTY, oldValue, newValue);
    }

    public int getCurrentValue() {
        return currentValue;
    }

    public int getLowerBound() {
        return lowerBound;
    }

    public int getUpperBound() {
        return upperBound;
    }
}
