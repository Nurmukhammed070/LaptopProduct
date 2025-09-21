package factory;

public class FactoryDemo {
    public static void main(String[] args) {
        Laptop gamingLaptop = LaptopFactory.createLaptop(LaptopType.GAMING);
        gamingLaptop.showSpecifications();

        Laptop businessLaptop = LaptopFactory.createLaptop(LaptopType.BUSINESS);
        businessLaptop.showSpecifications();

        Laptop ultrabook = LaptopFactory.createLaptop(LaptopType.ULTRABOOK);
        ultrabook.showSpecifications();
    }
}