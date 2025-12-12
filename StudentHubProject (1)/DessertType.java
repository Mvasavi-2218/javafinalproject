public enum DessertType {
    Cake(4.50),
    Cookie(1.25),
    Brownie(2.75),
    Pastry(3.00);

    private final double price;

    DessertType(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
}
