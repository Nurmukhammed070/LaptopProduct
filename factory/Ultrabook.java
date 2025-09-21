package factory;

public class Ultrabook implements Laptop {
    @Override
    public void showSpecifications() {
        System.out.println("Ultrabook: Slim design, SSD storage, Energy efficient");
    }
}