import java.io.*;
import java.util.*;

public class tryHeapsort {

    public static String[] readWords(String filename) {
        ArrayList<String> words = new ArrayList<>();


        try {
            Scanner scanner = new Scanner(new File(filename));
            while (scanner.hasNext()) {
                String word = scanner.next();
                words.add(word);
            }
            scanner.close();

        } catch (FileNotFoundException e){
            System.out.println("File not found: " + filename);
        }
        return words.toArray(new String[0]);

    }

    // Bubble up for top-down construction
    public static void bubbleUp(String[] heap, int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (heap[index].compareTo(heap[parent]) <= 0) {
                break;
            }
            String temp = heap[index];
            heap[index] = heap[parent];
            heap[parent] = temp;
            index = parent;
        }
    }
}
