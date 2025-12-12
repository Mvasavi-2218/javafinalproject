public class CafeOrder<T extends Enum<T>> implements Billable {

    private final T order;

    public CafeOrder(T order) {
        this.order = order;
    }

    @Override
    public double getCost() {
        if (order instanceof CoffeeType) {
            return ((CoffeeType) order).getPrice();
        } else if (order instanceof DessertType) {
            return ((DessertType) order).getPrice();
        }
        return 0;
    }

    @Override
    public String getDescription() {
        return order.name();
    }

    @Override
    public String toString() {
        return "Item: " + getDescription() + " Price: " + getCost();
    }
}
