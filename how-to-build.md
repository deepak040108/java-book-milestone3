# How to compile and run

You need a free JDK 17 or newer (check with `javac -version`). Open a terminal in this folder, then:

    javac item.java inventory_report.java
    java InventoryReport

## Collections used in this task
- ArrayList keeps items in the order you add them.
- HashMap links each category name to a running total, in no particular order.
- TreeMap keeps its keys sorted, which helps when printing categories alphabetically.

## Why are the file names lowercase?
A public class must live in a file with exactly its name, such as Item.java. These classes have no public keyword, so lowercase file names compile. Renaming them is optional.

If javac reports "cannot find symbol" for one of the classes, you compiled only one file: list every .java file in the command, or use javac *.java

Submit your .java files, not .class files. Do not put passwords, tokens or API keys in any code you share.
