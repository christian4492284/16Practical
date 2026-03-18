import java.io.*;
import java.util.*;

public class tryHeapsort {

    public static String[] readWords(String filename) {
        ArrayList<String> words = new ArrayList<>();


        try {
            Scanner scanner = new Scanner(new File(filename));
            while (scanner.hasNext()) {
                String word = scanner.next();

                word = word.toLowerCase();

                word = word.replaceAll("[^a-z]", "");

                if (word.length() > 0) {
                    words.add(word);
                }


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

    // Test with short array of 20 words
    public static void testWithSmallArray() {
        System.out.println("\nTesting with short array:");
        String[] test = {"zebra", "apple", "monkey", "dog", "cat",
                "elephant", "ball", "xray", "yellow", "queen",
                "king", "jack", "ace", "tree", "house",
                "car", "bike", "train", "plane", "boat"};

        // Test bottom-up
        String[] bu = test.clone();
        buildHeapBottomUp(bu);
        heapSort(bu);

        // Test top-down
        String[] td = test.clone();
        buildHeapTopDown(td);
        heapSort(td);

        // Verify
        System.out.print("Bottom-up result: ");
        for(int i = 0; i < 5; i++) System.out.print(bu[i] + " ");
        System.out.println("...");
        System.out.print("Top-down result:  ");
        for(int i = 0; i < 5; i++) System.out.print(td[i] + " ");
        System.out.println("...");
    }
    //Timing code
    public static long timeBottomUp(String[] words) {
        String[] copy = words.clone();
        long start = System.nanoTime();
        buildHeapBottomUp(copy);
        heapSort(copy);
        return System.nanoTime() - start;
    }

    public static long timeTopDown(String[] words) {
        String[] copy = words.clone();
        long start = System.nanoTime();
        buildHeapTopDown(copy);
        heapSort(copy);
        return System.nanoTime() - start;
    }

    //Display timings clearly
    public static void displayTimings(long buTime, long tdTime, int size) {
        System.out.println("\nTiming Results:");
        System.out.println("Words sorted: " + size);
        System.out.printf("Bottom-up: %.2f ms\n", buTime / 1_000_000.0);
        System.out.printf("Top-down:  %.2f ms\n", tdTime / 1_000_000.0);
        if (buTime < tdTime) {
            System.out.printf("Bottom-up is %.1f%% faster\n",
                    ((double)tdTime / buTime - 1) * 100);
        } else {
            System.out.printf("Top-down is %.1f%% faster\n",
                    ((double)buTime / tdTime - 1) * 100);
        }
    }

    public static void main(String[] args) {
        //Test with small array first
        testWithSmallArray();

        // Read words from last week's cleaned file
        String[] words = readWords("joyce1922_ulysses-1.text");
        if (words.length == 0) return;

        //Run timings
        System.out.println("\nRunning timings on " + words.length + " words...");
        long buTime = timeBottomUp(words);
        long tdTime = timeTopDown(words);

        //Display results
        displayTimings(buTime, tdTime, words.length);
    }
}
//done