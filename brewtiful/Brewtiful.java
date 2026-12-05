public class Brewtiful {
    public static void main(String[] args) {
        // Plain Black Coffee
        Coffee order1 = new BlackCoffee();
        printOrder(1, order1);

        // Black Coffee + Milk
        Coffee order2 = new Milk(new BlackCoffee());
        printOrder(2, order2);

        // Black Coffee + Milk + Caramel Syrup
        Coffee order3 = new CaramelSyrup(new Milk(new BlackCoffee()));
        printOrder(3, order3);

        // Black Coffee + Caramel Syrup + Milk (order of wrapping can differ)
        Coffee order4 = new Milk(new CaramelSyrup(new BlackCoffee()));
        printOrder(4, order4);
    }

    private static void printOrder(int number, Coffee coffee) {
        System.out.println("Order " + number);
        System.out.println("Description: " + coffee.getDescription());
        System.out.printf("Cost: PHP %.2f%n", coffee.getCost());
        System.out.println("----------------------");
    }
}