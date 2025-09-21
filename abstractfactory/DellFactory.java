package abstractfactory;

import factory.*;

public class DellFactory implements LaptopAbstractFactory {
    @Override
    public Laptop createGamingLaptop() {
        return new GamingLaptop();
    }

    @Override
    public Laptop createBusinessLaptop() {
        return new BusinessLaptop();
    }

    @Override
    public Laptop createUltrabook() {
        return new Ultrabook();
    }
}