package abstractfactory;

import factory.*;

public class AppleFactory implements LaptopAbstractFactory {
    @Override
    public Laptop createGamingLaptop() {
        return new GamingLaptop(); // Допустим Apple тоже делает игровой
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