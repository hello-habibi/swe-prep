package designpatterns.creational.factory;

public class ClientApp {
    public static void main(String[] args) {
        Plan domestic = FactoryPlan.getPlan("domestic");
        Plan commercial = FactoryPlan.getPlan("commercial");

        domestic.calculateBil(10);
        commercial.calculateBil(500);
    }
}
