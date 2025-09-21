package abstractfactory;

public class FactoryProducer {
    public static LaptopAbstractFactory getFactory(String brand) {
        if ("Dell".equalsIgnoreCase(brand)) {
            return new DellFactory();
        } else if ("Apple".equalsIgnoreCase(brand)) {
            return new AppleFactory();
        }
        throw new IllegalArgumentException("Unknown brand: " + brand);
    }
}