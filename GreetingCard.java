public class GreetingCard extends BouquetItem {
    private boolean addCard;
    private String message;

    public GreetingCard() {
        super("Greeting Card", 0.0);
        this.addCard = false;
        this.message = "";
    }

    public GreetingCard(boolean addCard, String message, double price) {
        super("Greeting Card", addCard ? price : 0.0);
        this.addCard = addCard;
        this.message = normalizeMessage(message);
    }

    private String normalizeMessage(String message) {
        return (message == null) ? "" : message.trim();
    }

    public void addGreetingCard(boolean addCard, String message, double price) {
        this.addCard = addCard;
        this.message = normalizeMessage(message);
        setPrice(addCard ? price : 0.0);
    }

    public boolean isAddCard() {
        return addCard;
    }

    public void setAddCard(boolean addCard) {
        this.addCard = addCard;
        if (!addCard) {
            setPrice(0.0);
        }
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = normalizeMessage(message);
    }

    public String getItemCategory() {
        return "GreetingCard";
    }
}