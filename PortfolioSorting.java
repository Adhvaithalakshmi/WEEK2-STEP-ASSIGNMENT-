import java.util.*;

public class PortfolioSorting {

    // Asset class
    static class Asset {
        String name;
        double returnRate;
        double volatility;

        Asset(String name, double returnRate, double volatility) {
            this.name = name;
            this.returnRate = returnRate;
            this.volatility = volatility;
        }

        public String toString() {
            return name + ":" + returnRate + "%";
        }
    }

    // 🔹 Merge Sort (Ascending by returnRate, STABLE)
    static void mergeSort(Asset[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    static void merge(Asset[] arr, int left, int mid, int right) {
        Asset[] temp = new Asset[right - left + 1];

        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {
            // Stable: <= keeps original order for equal returnRate
            if (arr[i].returnRate <= arr[j].returnRate) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        while (i <= mid) temp[k++] = arr[i++];
        while (j <= right) temp[k++] = arr[j++];

        System.arraycopy(temp, 0, arr, left, temp.length);
    }

    // 🔹 Quick Sort (DESC returnRate, ASC volatility)
    static void quickSort(Asset[] arr, int low, int high) {
        if (low < high) {
            int pi = partitionMedianOf3(arr, low, high); // using median-of-3

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    // 🔹 Median-of-3 Pivot Selection
    static int medianOf3(Asset[] arr, int low, int high) {
        int mid = (low + high) / 2;

        Asset a = arr[low];
        Asset b = arr[mid];
        Asset c = arr[high];

        if (a.returnRate > b.returnRate) { Asset temp = a; a = b; b = temp; }
        if (a.returnRate > c.returnRate) { Asset temp = a; a = c; c = temp; }
        if (b.returnRate > c.returnRate) { Asset temp = b; b = c; c = temp; }

        return mid; // approximate median index
    }

    static int partitionMedianOf3(Asset[] arr, int low, int high) {

        int pivotIndex = medianOf3(arr, low, high);
        Asset pivot = arr[pivotIndex];

        // Move pivot to end
        Asset temp = arr[pivotIndex];
        arr[pivotIndex] = arr[high];
        arr[high] = temp;

        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j].returnRate > pivot.returnRate ||
                    (arr[j].returnRate == pivot.returnRate &&
                            arr[j].volatility < pivot.volatility)) {

                i++;
                Asset t = arr[i];
                arr[i] = arr[j];
                arr[j] = t;
            }
        }

        // Place pivot correctly
        Asset t = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = t;

        return i + 1;
    }

    public static void main(String[] args) {

        // Sample Input
        Asset[] assets = {
                new Asset("AAPL", 12, 5),
                new Asset("TSLA", 8, 9),
                new Asset("GOOG", 15, 4)
        };

        System.out.println("Input Assets:");
        System.out.println(Arrays.toString(assets));
        System.out.println();

        // 🔹 Merge Sort (Ascending)
        Asset[] mergeArr = assets.clone();
        mergeSort(mergeArr, 0, mergeArr.length - 1);
        System.out.println("Merge Sort (Ascending): " + Arrays.toString(mergeArr));

        // 🔹 Quick Sort (Descending + volatility)
        Asset[] quickArr = assets.clone();
        quickSort(quickArr, 0, quickArr.length - 1);
        System.out.println("Quick Sort (DESC + volatility): " + Arrays.toString(quickArr));
    }
}