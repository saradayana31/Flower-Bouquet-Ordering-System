public class BouquetSize extends BouquetItem {
    private String sizeOption;

    public BouquetSize() {
        super("Small", 0.0);
        this.sizeOption = "Small";
    }

    public BouquetSize(String sizeOption, double price) {
        super(sizeOption, price);
        this.sizeOption = normalizeSize(sizeOption);
    }

    private String normalizeSize(String sizeOption) {
        if (sizeOption == null || sizeOption.trim().isEmpty()) {
            return "Small";
        }
        return sizeOption.trim();
    }

    public String selectSize() {
        return this.sizeOption;
    }

    public String selectSize(String sizeOption, double price) {
        setSizeOption(sizeOption);
        setPrice(price);
        return this.sizeOption;
    }

    public String getSizeOption() {
        return sizeOption;
    }

    public void setSizeOption(String sizeOption) {
        this.sizeOption = normalizeSize(sizeOption);
        setName(this.sizeOption);
    }

    public String getItemCategory() {
        return "BouquetSize";
    }
}
