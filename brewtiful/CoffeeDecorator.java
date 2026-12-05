public class CoffeeDecorator implements Coffee {
    private Coffee wrappedCoffee;

    public CoffeeDecorator(Coffee wrappedCoffee) {
        this.wrappedCoffee = wrappedCoffee;
    }

    public void setWrappedCoffee(Coffee wrappedCoffee) {
        this.wrappedCoffee = wrappedCoffee;
    }

    protected Coffee getWrappedCoffee() {
        return wrappedCoffee;
    }
}