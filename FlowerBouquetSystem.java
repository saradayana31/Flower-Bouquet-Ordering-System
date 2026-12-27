import java.util.ArrayList;
import java.util.List;

public class FlowerBouquetSystem {
    private Flower flower;
    private BouquetSize bouquetSize;
    private Wrapping wrapping;
    private GreetingCard greetingCard;
    private BouquetOrder order;
    private List<BouquetOrder> submittedOrders;

    public FlowerBouquetSystem(
           Flower flower,
           BouquetSize bouquetSize,
           Wrapping wrapping,
           GreetingCard greetingCard) {
        this.flower = flower;
        this.bouquetSize = bouquetSize;
        this.wrapping = wrapping;
        this.greetingCard = greetingCard;
        this.order = new BouquetOrder();
        this.submittedOrders = new ArrayList<>();  

        }

    public double calculateTotalPrice() {
        double total = 0.0;
        if (flower != null){
            total += flower.getPrice();
        }
        if (bouquetSize != null){
            total += bouquetSize.getPrice();
        }
        if (wrapping != null) {
            total += wrapping.getPrice();
        }
        if (greetingCard != null) {
            total += greetingCard.getPrice();
        }
        return total;
    }

    public void confirmOrder(){
        double total = calculateTotalPrice();
        StringBuilder sb = new StringBuilder();

        if (flower != null) {
            sb.append("Flower: ").append(flower.getFlowerType())
              .append(" (x").append(flower.getQuantity()).append(")")
              .append(" - RM ").append(String.format("%.2f", flower.getPrice())).append("\n");
        }
        if (bouquetSize != null) {
            sb.append("Size: ").append(bouquetSize.getSizeOption())
              .append(" - RM ").append(String.format("%.2f", bouquetSize.getPrice())).append("\n");
        }
        if (wrapping != null) {
            sb.append("Wrapping: ").append(wrapping.getWrapStyle())
              .append(" - RM ").append(String.format("%.2f", wrapping.getPrice())).append("\n");
        }
        if (greetingCard != null){
            sb.append("Greeting Card: ").append(greetingCard.isAddCard() ? "Yes" : "No")
              .append(" - RM ").append(String.format("%.2f", greetingCard.getPrice())).append("\n");
              String msg = greetingCard.getMessage();
            if (greetingCard.isAddCard() && msg != null && !msg.isEmpty()){
                sb.append("Message: ").append(greetingCard.getMessage()).append("\n");                
            }
        }
        sb.append("Total Price: RM ").append(String.format("%.2f", total));

        order.setOrderDetails(total, sb.toString());

        BouquetOrder record = new BouquetOrder();
        record.setOrderDetails(total, sb.toString());
        submittedOrders.add(record);
    }

    public BouquetOrder getOrder() {
        return order;
    }

    public List<BouquetOrder> getSubmittedOrders() {
        return submittedOrders;
    }
}