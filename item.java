/**
 * One stock line for Sample Store A, a fictional shop.
 * This class is complete; your work is in inventory_report.java.
 */
class Item {
    private final String name;
    private final String category;
    private final int quantity;

    Item(String name, String category, int quantity) {
        this.name = name;
        this.category = category;
        this.quantity = quantity;
    }

    String getName() {
        return name;
    }

    String getCategory() {
        return category;
    }

    int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return name + " (" + category + "): " + quantity + " units";
    }
}
