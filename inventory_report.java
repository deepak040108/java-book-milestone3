import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * EdBytes practice pack: a shop inventory with collections.
 * Compile: javac item.java inventory_report.java
 * Run:     java InventoryReport
 * Sample Store A and its stock are invented. Quantities are units on the shelf.
 */
class InventoryReport {
    // Each row: item name, category, quantity in units.
    static final String[][] DATA = {
        {"Notebook", "Stationery", "35"},
        {"Pencil", "Stationery", "120"},
        {"Eraser", "Stationery", "8"},
        {"Water bottle", "Kitchen", "14"},
        {"Lunch box", "Kitchen", "6"},
        {"Desk lamp", "Electronics", "9"},
        {"USB cable", "Electronics", "22"},
        {"Phone stand", "Electronics", "17"}
    };
    static final int RESTOCK_BELOW = 10;

    public static void main(String[] args) {
        System.out.println("Sample Store A stock report (fictional data)");
        List<Item> items = new ArrayList<>();

        // 1: turn every DATA row into an Item, store it and print it with a number
        int number = 1;
        for (String[] row : DATA) {
            Item item = new Item(row[0], row[1], Integer.parseInt(row[2]));
            items.add(item);
            System.out.println(number + ". " + item);
            number++;
        }

        // 2: add each item's quantity to its category's running total
        Map<String, Integer> totals = new HashMap<>();
        for (Item item : items) {
            totals.put(item.getCategory(),
                    totals.getOrDefault(item.getCategory(), 0) + item.getQuantity());
        }

        // 3: copy into a TreeMap so the categories print in alphabetical order
        System.out.println();
        System.out.println("Category totals (A-Z):");
        Map<String, Integer> sortedTotals = new TreeMap<>(totals);
        for (Map.Entry<String, Integer> entry : sortedTotals.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " units");
        }

        // 4: restock alerts for items below the limit
        System.out.println();
        System.out.println("Restock alerts (fewer than " + RESTOCK_BELOW + " units):");
        boolean anyRestock = false;
        for (Item item : items) {
            if (item.getQuantity() < RESTOCK_BELOW) {
                System.out.println("RESTOCK: " + item.getName() + " has only "
                        + item.getQuantity() + " units");
                anyRestock = true;
            }
        }
        if (!anyRestock) {
            System.out.println("No items need restocking.");
        }
    }
}
