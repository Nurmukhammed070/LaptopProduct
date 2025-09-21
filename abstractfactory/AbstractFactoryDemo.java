package abstractfactory;

import factory.Laptop;

public class AbstractFactoryDemo {
    public static void main(String[] args) {
        LaptopAbstractFactory dellFactory = FactoryProducer.getFactory("Dell");
        Laptop dellGaming = dellFactory.createGamingLaptop();
        dellGaming.showSpecifications();

        LaptopAbstractFactory appleFactory = FactoryProducer.getFactory("Apple");
        Laptop appleBusiness = appleFactory.createBusinessLaptop();
        appleBusiness.showSpecifications();
    }
}