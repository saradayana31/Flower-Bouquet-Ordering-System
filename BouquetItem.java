public abstract class BouquetItem {
    private String name;
    private double price;

    public BouquetItem() {
        this.name = "";
        this.price = 0.0;
    }

    public BouquetItem(String name, double price) {
        this.name = (name == null) ? "" : name.trim();
        this.price = validatePrice(price);
    }

    private double validatePrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        return price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = (name == null) ? "" : name.trim();
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = validatePrice(price);
    }

    public abstract String getItemCategory();
}
