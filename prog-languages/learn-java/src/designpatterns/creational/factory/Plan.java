package designpatterns.creational.factory;

public abstract class Plan {
    protected double rate;

    abstract public void setRate();

    public void calculateBil(int units) {
        setRate();
        System.out.println("Total bil: " + units * rate);
    }
}
