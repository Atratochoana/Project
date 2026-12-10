import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ShoppingList {
    private static final out o = new out();


    public static void main(String[] args) {

        printCurrent();

        int selection = 0;
        do {

            o.printBorder();

            Scanner scanner = new Scanner(System.in);

            System.out.println("1. Add a new item to your shopping list");
            System.out.println("2. Update how many of one item you have collected");
            System.out.println("3. Remove an Item");
            System.out.println("4. Exit the program");
            int output = scanner.nextInt();
            scanner.nextLine();

            switch (output){
                case 1:
                    System.out.println("Enter your new Items name ");
                    String name = scanner.nextLine();
                    System.out.println("Enter how much of this product you want to collect ");
                    int count = scanner.nextInt();
                    scanner.nextLine();
                    addItem(name, count);
                    break;
                case 2:
                    System.out.println("Enter your Items name ");
                    name = scanner.nextLine();
                    System.out.println("Enter how much of this product have you collected ");
                    count = scanner.nextInt();
                    scanner.nextLine();
                    updateItem(name, count);
                    break;
                case 3:
                    System.out.println("Enter your Items name ");
                    name = scanner.nextLine();
                    removeItem(name);
                    break;
                case 4:
                    selection = 4;
                    break;
                default:
                    System.out.println("Invalid input try again.");
                    break;
                    
            }
            
        } while (selection != 4);
    }

    public static void addItem(String item, int count) {
        String fileName = "Items.json";

        JsonObject itemObj;

        try (FileReader reader = new FileReader(fileName)) {
            itemObj = JsonParser.parseReader(reader).getAsJsonObject();
        } catch (Exception e) {
            itemObj = new JsonObject();
            itemObj.add("PlaceHolder", new JsonArray());
}

        JsonArray items =  itemObj.getAsJsonArray("Items");

        JsonObject newItem = new JsonObject();
        newItem.addProperty("Name", item);
        newItem.addProperty("NumToCollect", count);
        newItem.addProperty("NumsCollected", 0);

        items.add(newItem);

        try (FileWriter writer = new FileWriter("Items.json")) {
            writer.write(itemObj.toString());
            writer.close();

        } catch (IOException e) {
            System.out.println("Failed");
        }
        
        o.addLine(item, 0, count);
    }

    public static void updateItem(String item, int NumsCollected) {
        String fileName = "Items.json";

        JsonObject itemObj;

        try (FileReader reader = new FileReader(fileName)) {
            itemObj = JsonParser.parseReader(reader).getAsJsonObject();
        } catch (Exception e) {
            itemObj = new JsonObject();
            itemObj.add(item, new JsonArray());
        }

        JsonArray items =  itemObj.getAsJsonArray("Items");

        int size = (items.asList().size());

        for (int i = 0; i < size; i++) {
            JsonObject it = items.get(i).getAsJsonObject();
            if (it.get("Name").toString().equals('"' + item + '"')) {
                it.addProperty("NumsCollected", NumsCollected);
                o.updateItem(i, NumsCollected);
            }
        }

        try (FileWriter writer = new FileWriter("Items.json")) {
            writer.write(itemObj.toString());
            writer.close();

        } catch (IOException e) {
            System.out.println("Failed");
        }
        
    }

    public static void removeItem(String item) {
        String fileName = "Items.json";

        JsonObject itemObj;

        try (FileReader reader = new FileReader(fileName)) {
            itemObj = JsonParser.parseReader(reader).getAsJsonObject();
        } catch (Exception e) {
            itemObj = new JsonObject();
            itemObj.add("PlaceHolder", new JsonArray());
        }

        JsonArray items =  itemObj.getAsJsonArray("Items");

        int size = (items.asList().size());

        boolean removed = false;

        for (int i = 0; i < size; i++) {
            JsonObject it = items.get(i).getAsJsonObject();
            if (it.get("Name").toString().equals('"' + item + '"')) {
                items.remove(i);
                o.removeItem(i);
                removed = true;
                System.out.println("Removed " + item);
            }
        }
        if (!removed) System.out.println("Item name not found! Please try again.");

        try (FileWriter writer = new FileWriter("Items.json")) {
            writer.write(itemObj.toString());
            writer.close();

        } catch (IOException e) {
            System.out.println("Failed");
        }
    }

    public static JsonObject readItems() {
        String fileName = "Items.json";

        JsonObject itemObj;

        try (FileReader reader = new FileReader(fileName)) {
            itemObj = JsonParser.parseReader(reader).getAsJsonObject();
        } catch (Exception e) {
            itemObj = new JsonObject();
        }
        return itemObj;
    }

    public static void printCurrent() {
        JsonObject itemObj = readItems();

        JsonArray items =  itemObj.getAsJsonArray("Items");

        int size = (items.asList().size());

        for (int i = 0; i < size; i++) {
            JsonObject it = items.get(i).getAsJsonObject();
            
            o.addLine(it.get("Name").getAsString(), it.get("NumsCollected").getAsInt(), it.get("NumToCollect").getAsInt());
        }
    }

    public static int getCollected(String name) {
        JsonObject itemObj = readItems();

        JsonArray items =  itemObj.getAsJsonArray("Items");

        int size = (items.asList().size());

        for (int i = 0; i < size; i++) {
            JsonObject it = items.get(i).getAsJsonObject();

            if (it.get("Name").getAsString().equals(name)) {
                return (it.get("NumsCollected").getAsInt());
            }
        }

        return 0;
    }

    public static int getToCollect(String name) {
        JsonObject itemObj = readItems();

        JsonArray items =  itemObj.getAsJsonArray("Items");

        int size = (items.asList().size());

        for (int i = 0; i < size; i++) {
            JsonObject it = items.get(i).getAsJsonObject();

            if (it.get("Name").getAsString().equals(name)) {
                return (it.get("NumToCollect").getAsInt());
            }
        }

        return 0;
    }

    public static void setCollected(String name, int collected) {
        JsonObject itemObj = readItems();

        JsonArray items =  itemObj.getAsJsonArray("Items");

        int size = (items.asList().size());

        for (int i = 0; i < size; i++) {
            JsonObject it = items.get(i).getAsJsonObject();

            if (it.get("Name").getAsString().equals(name)) {
                it.addProperty("NumsCollected", collected);
                System.out.println("Updated Items collected");
            }
        }

        try (FileWriter writer = new FileWriter("Items.json")) {
            writer.write(itemObj.toString());
            writer.close();

        } catch (IOException e) {
            System.out.println("Failed");
        }
    }

    public static void createItem(String name, int toCollect) {
        String fileName = "Items.json";

        JsonObject itemObj;

        try (FileReader reader = new FileReader(fileName)) {
            itemObj = JsonParser.parseReader(reader).getAsJsonObject();
        } catch (Exception e) {
            itemObj = new JsonObject();
            itemObj.add("PlaceHolder", new JsonArray());
}

        JsonArray items =  itemObj.getAsJsonArray("Items");

        JsonObject newItem = new JsonObject();
        newItem.addProperty("Name", name);
        newItem.addProperty("NumToCollect", toCollect);
        newItem.addProperty("NumsCollected", 0);

        items.add(newItem);

        try (FileWriter writer = new FileWriter("Items.json")) {
            writer.write(itemObj.toString());
            writer.close();

        } catch (IOException e) {
            System.out.println("Failed");
        }
    }

    public static boolean deleteItem(String name) {
        String fileName = "Items.json";

        JsonObject itemObj;

        try (FileReader reader = new FileReader(fileName)) {
            itemObj = JsonParser.parseReader(reader).getAsJsonObject();
        } catch (Exception e) {
            itemObj = new JsonObject();
            itemObj.add("PlaceHolder", new JsonArray());
        }

        JsonArray items =  itemObj.getAsJsonArray("Items");

        int size = (items.asList().size());

        boolean removed = false;

        for (int i = 0; i < size; i++) {
            JsonObject it = items.get(i).getAsJsonObject();
            if (it.get("Name").toString().equals('"' + name + '"')) {
                items.remove(i);
                removed = true;
                System.out.println("Removed " + name);
            }
        }
        if (!removed) System.out.println("Item name not found! Please try again.");

        try (FileWriter writer = new FileWriter("Items.json")) {
            writer.write(itemObj.toString());
            writer.close();
            return true;

        } catch (IOException e) {
            System.out.println("Failed");
            return false;
        }
    }
};