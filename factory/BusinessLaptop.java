package factory;

public class BusinessLaptop implements Laptop {
    @Override
    public void showSpecifications() {
        System.out.println("Business Laptop: Efficient CPU, Long battery life, Lightweight");
    }
}