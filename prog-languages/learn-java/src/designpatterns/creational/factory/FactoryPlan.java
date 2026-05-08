package designpatterns.creational.factory;

public class FactoryPlan {
    public static Plan getPlan(String type) {
        if (type == null || type.length() == 0) {
            return null;
        }

        if (type.equalsIgnoreCase("domestic")) {
            return new DomesticPlan();
        } else if (type.equalsIgnoreCase("commercial")) {
            return new CommercialPlan();
        }

        return null;
    }
}
