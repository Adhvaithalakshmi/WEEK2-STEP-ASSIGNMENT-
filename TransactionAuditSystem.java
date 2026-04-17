import java.util.*;

public class TransactionAuditSystem {

    // Transaction class
    static class Transaction {
        String id;
        double fee;
        String timestamp;

        Transaction(String id, double fee, String timestamp) {
            this.id = id;
            this.fee = fee;
            this.timestamp = timestamp;
        }

        public String toString() {
            return id + ":" + fee + "@" + timestamp;
        }
    }

    // 🔹 Bubble Sort (by fee)
    static void bubbleSortByFee(List<Transaction> list) {
        int n = list.size();
        int swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).fee > list.get(j + 1).fee) {
                    // swap
                    Transaction temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                    swapped = true;
                    swaps++;
                }
            }

            if (!swapped) break; // early termination
        }

        System.out.println("Bubble Sort (by fee): " + list);
        System.out.println("Swaps performed: " + swaps + "\n");
    }

    // 🔹 Insertion Sort (by fee + timestamp)
    static void insertionSortByFeeAndTime(List<Transaction> list) {

        for (int i = 1; i < list.size(); i++) {
            Transaction key = list.get(i);
            int j = i - 1;

            // Compare fee first, then timestamp
            while (j >= 0 && (
                    list.get(j).fee > key.fee ||
                            (list.get(j).fee == key.fee &&
                                    list.get(j).timestamp.compareTo(key.timestamp) > 0)
            )) {
                list.set(j + 1, list.get(j));
                j--;
            }

            list.set(j + 1, key);
        }

        System.out.println("Insertion Sort (fee + timestamp): " + list + "\n");
    }

    // 🔹 Outlier Detection (>50)
    static void detectOutliers(List<Transaction> list) {
        System.out.print("High-fee outliers (>50): ");

        boolean found = false;
        for (Transaction t : list) {
            if (t.fee > 50) {
                System.out.print(t + " ");
                found = true;
            }
        }

        if (!found) {
            System.out.print("None");
        }

        System.out.println("\n");
    }

    public static void main(String[] args) {

        // Sample Input
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction("id1", 10.5, "10:00"));
        transactions.add(new Transaction("id2", 25.0, "09:30"));
        transactions.add(new Transaction("id3", 5.0, "10:15"));

        System.out.println("Input Transactions:");
        for (Transaction t : transactions) {
            System.out.println(t);
        }
        System.out.println();

        // Bubble Sort (small batch)
        List<Transaction> bubbleList = new ArrayList<>(transactions);
        bubbleSortByFee(bubbleList);

        // Insertion Sort (medium batch)
        List<Transaction> insertionList = new ArrayList<>(transactions);
        insertionSortByFeeAndTime(insertionList);

        // Outlier detection
        detectOutliers(transactions);
    }
}