import java.util.*;

public class AccountSearchSystem {

    // 🔹 Linear Search (First Occurrence)
    static int linearFirst(String[] arr, String target) {
        int comparisons = 0;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i].equals(target)) {
                System.out.println("Linear First Occurrence: index " + i +
                        " (" + comparisons + " comparisons)");
                return i;
            }
        }

        System.out.println("Linear First Occurrence: Not Found (" + comparisons + " comparisons)");
        return -1;
    }

    // 🔹 Linear Search (Last Occurrence)
    static int linearLast(String[] arr, String target) {
        int comparisons = 0;
        int lastIndex = -1;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i].equals(target)) {
                lastIndex = i;
            }
        }

        System.out.println("Linear Last Occurrence: index " + lastIndex +
                " (" + comparisons + " comparisons)");
        return lastIndex;
    }

    // 🔹 Binary Search (Find One Match)
    static int binarySearch(String[] arr, String target) {
        int low = 0, high = arr.length - 1;
        int comparisons = 0;

        while (low <= high) {
            int mid = (low + high) / 2;
            comparisons++;

            int cmp = arr[mid].compareTo(target);

            if (cmp == 0) {
                System.out.println("Binary Search: index " + mid +
                        " (" + comparisons + " comparisons)");
                return mid;
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Binary Search: Not Found (" + comparisons + " comparisons)");
        return -1;
    }

    // 🔹 Count Occurrences using Binary Search Expansion
    static int countOccurrences(String[] arr, String target) {
        int index = binarySearch(arr, target);
        if (index == -1) return 0;

        int count = 1;

        // Left side
        int left = index - 1;
        while (left >= 0 && arr[left].equals(target)) {
            count++;
            left--;
        }

        // Right side
        int right = index + 1;
        while (right < arr.length && arr[right].equals(target)) {
            count++;
            right++;
        }

        System.out.println("Total Occurrences of " + target + ": " + count);
        return count;
    }

    public static void main(String[] args) {

        // Sample Input (unsorted for linear)
        String[] logs = {"accB", "accA", "accB", "accC"};

        String target = "accB";

        System.out.println("Original Logs:");
        System.out.println(Arrays.toString(logs));
        System.out.println();

        // 🔹 Linear Search
        linearFirst(logs, target);
        linearLast(logs, target);

        // 🔹 Sort for Binary Search
        Arrays.sort(logs);
        System.out.println("\nSorted Logs:");
        System.out.println(Arrays.toString(logs));
        System.out.println();

        // 🔹 Binary Search + Count
        countOccurrences(logs, target);
    }
}