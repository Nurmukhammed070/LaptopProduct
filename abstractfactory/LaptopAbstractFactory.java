package abstractfactory;

import factory.Laptop;

public interface LaptopAbstractFactory {
    Laptop createGamingLaptop();
    Laptop createBusinessLaptop();
    Laptop createUltrabook();
}