package enums;

public enum InventoryItem {

    BACKPACK("Sauce Labs Backpack", "add-to-cart-sauce-labs-backpack", "remove-sauce-labs-backpack"),
    BIKE_LIGHT("Sauce Labs Bike Light", "add-to-cart-sauce-labs-bike-light", "remove-sauce-labs-bike-light"),
    BOLT_TSHIRT("Sauce Labs Bolt T-Shirt", "add-to-cart-sauce-labs-bolt-t-shirt", "remove-sauce-labs-bolt-t-shirt"),
    FLEECE_JACKET("Sauce Labs Fleece Jacket", "add-to-cart-sauce-labs-fleece-jacket", "remove-sauce-labs-fleece-jacket"),
    ONESIE("Sauce Labs Onesie", "add-to-cart-sauce-labs-onesie", "remove-sauce-labs-onesie"),
    RED_TSHIRT("Test.allTheThings() T-Shirt (Red)",
            "add-to-cart-test.allthethings()-t-shirt-(red)",
            "remove-test.allthethings()-t-shirt-(red)");

    private final String displayName;
    private final String addToCartDataTest;
    private final String removeDataTest;

    InventoryItem(String displayName, String addToCartDataTest, String removeDataTest) {
        this.displayName = displayName;
        this.addToCartDataTest = addToCartDataTest;
        this.removeDataTest = removeDataTest;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getAddToCartDataTest() {
        return addToCartDataTest;
    }

    public String getRemoveDataTest() {
        return removeDataTest;
    }
}

