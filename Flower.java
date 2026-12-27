public class Flower extends BouquetItem {
    private String flowerType;
    private int quantity;

    public Flower() {
        super("", 0.0);
        this.flowerType = "";
        this.quantity = 0;
    }

    public Flower(String flowerType, int quantity, double unitPrice) {
        super(flowerType, unitPrice);
        this.flowerType = (flowerType == null) ? "" : flowerType.trim();
        this.quantity = validateQuantity(quantity);
    }

    private int validateQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }
        return quantity;
    }

    public void viewFlowers() {
        System.out.println("Available Flowers: Roses, Sunflowers, Tulips, Orchids, Lilies");
    }

    public void customizeBouquet() {
        this.flowerType = "";
        this.quantity = 0;
        setName("");
        setPrice(0.0);
    }

    public void customizeBouquet(String flowerType, int quantity, double unitPrice) {
        this.flowerType = (flowerType == null) ? "" : flowerType.trim();
        this.quantity = validateQuantity(quantity);
        setName(this.flowerType);
        setPrice(unitPrice);
    }

    public String getFlowerType() {
        return flowerType;
    }

    public void viewFlowers() {
        System.out.println("Available Flowers: Roses, Sunflowers, Tulips, Orchids, Lilies");
    }

    public void customizeBouquet() {
        this.flowerType = "";
        this.quantity = 0;
        setName("");
        setPrice(0.0);
    }

    public void customizeBouquet(String flowerType, int quantity, double unitPrice) {
        this.flowerType = (flowerType == null) ? "" : flowerType.trim();
        this.quantity = validateQuantity(quantity);
        setName(this.flowerType);
        setPrice(unitPrice);
    }

    public String getFlowerType() {
        return flowerType;
    }

    public void setFlowerType(String flowerType) {
        this.flowerType = (flowerType == null) ? "" : flowerType.trim();
        setName(this.flowerType);
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = validateQuantity(quantity);
    }

    public double getUnitPrice() {
        return super.getPrice();
    }

    public void setUnitPrice(double unitPrice) {
        setPrice(unitPrice);
    }

    public double getTotalPrice() {
        return getUnitPrice() * quantity;
    }

    public double getPrice() {
        return getTotalPrice();
    }

    public String getItemCategory() {
        return "Flower";
    }
}