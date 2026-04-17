import java.util.*;

public class RiskThresholdLookup {

    // 🔹 Linear Search (unsorted)
    static void linearSearch(int[] arr, int target) {
        int comparisons = 0;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i] == target) {
                System.out.println("Linear: Found at index " + i +
                        " (" + comparisons + " comparisons)");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Linear: Not found (" + comparisons + " comparisons)");
        }
    }

    // 🔹 Binary Search for Floor & Ceiling
    static void findFloorCeiling(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int comparisons = 0;

        Integer floor = null;
        Integer ceiling = null;

        while (low <= high) {
            int mid = (low + high) / 2;
            comparisons++;

            if (arr[mid] == target) {
                floor = arr[mid];
                ceiling = arr[mid];
                break;
            }
            else if (arr[mid] < target) {
                floor = arr[mid]; // candidate
                low = mid + 1;
            }
            else {
                ceiling = arr[mid]; // candidate
                high = mid - 1;
            }
        }

        System.out.println("\nBinary Search Results (" + comparisons + " comparisons):");
        System.out.println("Floor (<= " + target + "): " + (floor != null ? floor : "None"));
        System.out.println("Ceiling (>= " + target + "): " + (ceiling != null ? ceiling : "None"));
    }

    // 🔹 Find Insertion Point (Lower Bound)
    static int findInsertionPoint(int[] arr, int target) {
        int low = 0, high = arr.length;

        while (low < high) {
            int mid = (low + high) / 2;

            if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }

    public static void main(String[] args) {

        // Unsorted for Linear
        int[] unsorted = {50, 10, 100, 25};

        // Sorted for Binary
        int[] sorted = {10, 25, 50, 100};

        int target = 30;

        System.out.println("Unsorted Risks:");
        System.out.println(Arrays.toString(unsorted));

        // 🔹 Linear Search
        linearSearch(unsorted, target);

        System.out.println("\nSorted Risks:");
        System.out.println(Arrays.toString(sorted));

        // 🔹 Binary Floor & Ceiling
        findFloorCeiling(sorted, target);

        // 🔹 Insertion Point
        int pos = findInsertionPoint(sorted, target);
        System.out.println("\nInsertion Position for " + target + ": index " + pos);
    }
}