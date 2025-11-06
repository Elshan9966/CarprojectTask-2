public class Main {
    public static void main(String[] args) {
        System.out.println("Hi, You welcome to Mr.Mauro's Car Shop Manager\n");

        Car supra = new Car("Supra Z", "Toyota", 1995, 55000.0, "White", 2);

        System.out.println(supra.toString());

        supra.sell(1);
        supra.delivery(2);

        // Print fields using getters
        System.out.println("\nUpdated car info:");
        System.out.println("Brand: " + supra.getBrand());
        System.out.println("Model: " + supra.getModel());
        System.out.println("Year: " + supra.getYear());
        System.out.println("Price: " + supra.getPrice());
        System.out.println("Color: " + supra.getColor());
        System.out.println("Quantity: " + supra.getQuantity());

        supra.setColor("Midnight Purple");
        supra.setPrice(60000.0);

        System.out.println("\nFinal stock report:");
        System.out.println(supra.toString());
    }
}
