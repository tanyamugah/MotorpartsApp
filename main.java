public class main {
    public static void main(String[] args) {

        // Create persons
        Customer customer = new Customer("Tanya", 101);
        ShopOwner owner = new ShopOwner("Mr. Mwangi", 1, 50000);

        // Create motor parts
        EnginePart engine = new EnginePart("Spark Plug", 1500);
        BodyPart body = new BodyPart("Side Mirror", 2500);

        // Demonstration
        customer.displayRole();
        customer.sellPart("Spark Plug", 2);

        owner.displayRole();
        owner.applyDiscount(10);

        engine.showPartDetails();
        body.showPartDetails();
    }
}