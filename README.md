# Milestone 3: A shop inventory with collections

## How to compile and run
Requires JDK 17 or newer. From this folder:

    javac item.java inventory_report.java
    java InventoryReport

## What I changed
Only inventory_report.java; item.java was already complete.
- Check 1: a loop turns each DATA row into an Item (Integer.parseInt for the quantity), adds it to the ArrayList and prints it with a number starting at 1.
- Check 2: a HashMap holds a running total per category, using getOrDefault to start from 0.
- Check 3: I copied the HashMap into a TreeMap, so the categories print alphabetically.
- Check 4: a loop prints a RESTOCK line for each item with fewer than 10 units, or "No items need restocking." if there are none.

## Normal test
With the supplied data the totals are Electronics 48, Kitchen 20 and Stationery 163, with three restock alerts (Eraser 8, Lunch box 6, Desk lamp 9). The full report is in output.txt.

## Boundary test
I changed the Desk lamp from 9 to 10 units. It then stopped appearing in the restock alerts, because the check is "fewer than 10" (< 10), so exactly 10 units is not low. I also set every quantity to 10 or more, and the program printed "No items need restocking." I then restored the original data.

## One decision I made
I kept the HashMap for the totals and only copied it into a TreeMap when printing. The HashMap does the adding up, and the TreeMap handles the sorted order, so each collection does one job.

## One thing I learned
A HashMap does not keep any order, so printing it directly could list the categories in any order. A TreeMap sorts its keys automatically, which is what makes an alphabetical report easy.
