public enum CoffeeType {
    Espresso(2.00),
    Latte(3.50),
    Mocha(4.00),
    Americano(2.50);

    private final double price;

    CoffeeType(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
}
