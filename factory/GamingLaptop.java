package factory;

public class GamingLaptop implements Laptop {
    @Override
    public void showSpecifications() {
        System.out.println("Gaming Laptop: High performance CPU, Dedicated GPU, RGB Keyboard");
    }
}