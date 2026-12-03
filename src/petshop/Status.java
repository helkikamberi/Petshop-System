package petshop;

public enum Status {
    AVAILABLE("Available", true),
    RESERVED("Reserved", false),
    SOLD("Sold", false);

    private final String label;
    private final boolean sellable;

    Status(String label, boolean sellable) {
        this.label = label;
        this.sellable = sellable;
    }

    public String getLabel() {
        return label;
    }

    public boolean isSellable() {
        return sellable;
    }
}
