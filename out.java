import java.util.ArrayList;

public class out {
    int length = 10;
    int depth = 2;
    ArrayList<String> items = new ArrayList<String>();
    ArrayList<Integer> collected = new ArrayList<Integer>();
    ArrayList<Integer> toCollect = new ArrayList<Integer>();

    public void printBorder() {
        System.out.print("+");

        for (int i = 0; i < length - 2; i++) {
            System.out.print("-");
        }
        System.out.println("+");
        for (int i = 0; i < depth -2; i++) {
            System.out.print("|");

            System.out.print(" " + (i+1) + ". ");

            System.out.print(items.get(i));

            int collectedDigits = Integer.toString(collected.get(i)).length();
            int targetDigits = Integer.toString(toCollect.get(i)).length();
            int end = length - 11 - collectedDigits - targetDigits - items.get(i).length();

            for (int x = 0; x < Math.max(0, end); x++) {
                System.out.print(" ");
            }

            System.out.print(" [" + collected.get(i) + "/" + toCollect.get(i) + "] ");

            System.out.println("|");
        }
        System.out.print("+");
        for (int i = 0; i < length - 2; i++) {
            System.out.print("-");
        }
        System.out.println("+");
        
    }

    public void addLine(String item, int NumCollected, int NumToCollect) {
        items.add(item);
        collected.add(NumCollected);
        toCollect.add(NumToCollect);
        int requiredLength = item.length() + 11 + Integer.toString(NumCollected).length() + Integer.toString(NumToCollect).length();
        length = Math.max(length, requiredLength);
        depth++;
    }

    public void updateItem(int index, int num){
        collected.set(index, num);

        for (int i=0; i < items.size();i++) {

            int maxLen = 0;

            String item = items.get(i);
            int NumCollected = collected.get(i);
            int NumToCollect = toCollect.get(i);
            int requiredLength = item.length() + 11 + Integer.toString(NumCollected).length() + Integer.toString(NumToCollect).length();
            if (requiredLength > maxLen) {
                maxLen = requiredLength;
            }
            length = maxLen;
        }
    }

    public void removeItem(int index){
        items.remove(index);
        collected.remove(index);
        toCollect.remove(index);
        depth--;

        for (int i=0; i < items.size();i++) {

            int maxLen = 0;

            String item = items.get(i);
            int NumCollected = collected.get(i);
            int NumToCollect = toCollect.get(i);
            int requiredLength = item.length() + 11 + Integer.toString(NumCollected).length() + Integer.toString(NumToCollect).length();
            if (requiredLength > maxLen) {
                maxLen = requiredLength;
            }
            length = maxLen;
        }
    }
}