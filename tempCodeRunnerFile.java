public class BouquetOrder {
    private double totalPrice;
    private String orderSummary;

    public BouquetOrder() {
        this.totalPrice = 0.0;
        this.orderSummary = "";
    }

    public void setOrderDetails(double totalPrice, String orderSummary) {
        this.totalPrice = totalPrice;
        this.orderSummary = orderSummary;
    }

    public double getTotal() {
        return totalPrice;
    }

    public String getSummary() {
        return orderSummary;
    }
}