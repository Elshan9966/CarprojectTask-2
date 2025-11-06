public class Car {
    private String model;
    private String brand;
    private int year;
    private double price;
    private String color;
    private int quantity;

    public Car(String model, String brand, int year, double price, String color, int quantity) {
        this.model = model;
        this.brand = brand;
        this.year = year;
        this.price = price;
        this.color = color;
        this.quantity = quantity;
    }

    public String getModel() { return model; }
    public String getBrand() { return brand; }
    public int getYear() { return year; }
    public double getPrice() { return price; }
    public String getColor() { return color; }
    public int getQuantity() { return quantity; }

    public void setModel(String model) { this.model = model; }
    public void setBrand(String brand) { this.brand = brand; }
    public void setYear(int year) { this.year = year; }
    public void setPrice(double price) { this.price = price; }
    public void setColor(String color) { this.color = color; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public void delivery(int amount) {
        quantity += amount;
        System.out.println(amount + " cars delivered. Total now: " + quantity);
    }

    public void sell(int amount) {
        if (amount <= quantity) {
            quantity -= amount;
            System.out.println(amount + " cars sold. Stock left: " + quantity);
        } else {
            System.out.println("Unfortunately cars are out of stock!");
        }
    }

    public String toString() {
        return "Car Info:\n" +
                "Brand: " + brand + "\n" +
                "Model: " + model + "\n" +
                "Year: " + year + "\n" +
                "Price: " + price + "\n" +
                "Color: " + color + "\n" +
                "Units in Stock: " + quantity;
    }
}
