package enums;

public enum ProductSort {

    NAME_A_TO_Z("az", "Name (A to Z)"),
    NAME_Z_TO_A("za", "Name (Z to A)"),
    PRICE_LOW_TO_HIGH("lohi", "Price (low to high)"),
    PRICE_HIGH_TO_LOW("hilo", "Price (high to low)");

    private final String value;
    private final String visibleText;

    ProductSort(String value, String visibleText) {
        this.value = value;
        this.visibleText = visibleText;
    }

    public String value() {
        return value;
    }

    public String text() {
        return visibleText;
    }
}


