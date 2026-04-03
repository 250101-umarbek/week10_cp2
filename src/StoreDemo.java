public class StoreDemo {
    public static void main(String[] args) {
        Printable[] inventory = {
                new Product("Coffee", 12.50),
                new TaxableProduct("Apple Watch", 250.00),
                new DigitalProduct("Java E-Book", 45.00, "http://books.com/java101"),
                new Product("Notebook", 5.00),
                new DigitalProduct("Python course", 99.99, "http://python.com/course")
        };

        double totalTax = 0;

        System.out.println("--- Store Inventory Report ---");
        for (Printable item : inventory) {
            item.print();

            if (item instanceof Taxable) {
                Taxable taxableItem = (Taxable) item;
                totalTax += taxableItem.calculateTax();
            }
            System.out.println();
        }

        System.out.println("------------------------------");
        System.out.printf("Total Tax Collected across store: $%.2f%n", totalTax);
    }
}