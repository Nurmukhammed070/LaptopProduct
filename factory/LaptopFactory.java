package factory;

public class LaptopFactory {
    public static Laptop createLaptop(LaptopType type) {
        switch (type) {
            case GAMING:
                return new GamingLaptop();
            case BUSINESS:
                return new BusinessLaptop();
            case ULTRABOOK:
                return new Ultrabook();
            default:
                throw new IllegalArgumentException("Unknown laptop type: " + type);
        }
    }
}