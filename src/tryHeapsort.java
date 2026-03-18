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

    // Bubble down for bottom-up construction and sorting
    public static void bubbleDown(String[] heap, int index, int size) {
        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int largest = index;

            if (left < size && heap[left].compareTo(heap[largest]) > 0) {
                largest = left;
            }
            if (right < size && heap[right].compareTo(heap[largest]) > 0) {
                largest = right;
            }
            if (largest == index) {
                break;
            }
            String temp = heap[index];
            heap[index] = heap[largest];
            heap[largest] = temp;
            index = largest;
        }
    }
    // 2(a) Build heap form bottom up
    public static void buildHeapBottomUp(String[] arr) {
        int n = arr.length;
        for (int i = n/2 - 1; i >= 0; i--) {
            bubbleDown(arr, i, n);
        }
    }

    //2(b) Build heap top down by running insert repeatedly
    public static void buildHeapTopDown(String[] arr){
        int n = arr.length;
        for (int i = 1; i<n ; i++){
            bubbleUp(arr, i);
        }
    }
    // Shared sorting algorithm
    public static void heapSort(String[] arr) {
        int n = arr.length;
        for (int i = n - 1; i > 0; i--) {
            String temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            bubbleDown(arr, 0, i);
        }
    }
}
