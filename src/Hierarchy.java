class Product implements Printable {
    protected String name;
    protected double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public void print() {
        System.out.printf("Product: %s | Price: $%.2f%n", name, price);
    }
}

class TaxableProduct extends Product implements Taxable {
    public TaxableProduct(String name, double price) {
        super(name, price);
    }

    @Override
    public double calculateTax() {
        return price * TAX_RATE;
    }

    @Override
    public void print() {
        double tax = calculateTax();
        System.out.printf("Taxable Product: %s | Base: $%.2f | Tax: $%.2f | Total: $%.2f%n",
                name, price, tax, (price + tax));
    }
}

class DigitalProduct extends TaxableProduct {
    private String downloadUrl;

    public DigitalProduct(String name, double price, String downloadUrl) {
        super(name, price);
        this.downloadUrl = downloadUrl;
    }

    @Override
    public void print() {
        super.print();
        System.out.println("   -> Download at: " + downloadUrl);
    }
}