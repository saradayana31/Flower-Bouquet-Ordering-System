public class Wrapping extends BouquetItem {
    private String wrapStyle;

    public Wrapping() {
        super("Standard Paper", 0.0);
        this.wrapStyle = "Standard Paper";
    }

    public Wrapping(String wrapStyle, double price) {
        super(wrapStyle, price);
        this.wrapStyle = normalizeWrapStyle(wrapStyle);
    }

    private String normalizeWrapStyle(String wrapStyle) {
        if (wrapStyle == null || wrapStyle.trim().isEmpty()) {
            return "Standard Paper";
        }
        return wrapStyle.trim();
    }

    public String getWrapStyle() {
        return wrapStyle;
    }

    public void setWrapStyle(String wrapStyle) {
        this.wrapStyle = normalizeWrapStyle(wrapStyle);
        setName(this.wrapStyle);
    }
    
    public String getItemCategory() {
        return "Wrapping";
    }
}