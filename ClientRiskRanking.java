import java.util.*;

public class ClientRiskRanking {

    // Client class
    static class Client {
        String name;
        int riskScore;
        double accountBalance;

        Client(String name, int riskScore, double accountBalance) {
            this.name = name;
            this.riskScore = riskScore;
            this.accountBalance = accountBalance;
        }

        public String toString() {
            return name + ":" + riskScore;
        }
    }

    // 🔹 Bubble Sort (Ascending by Risk Score)
    static void bubbleSortAsc(Client[] arr) {
        int n = arr.length;
        int swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].riskScore > arr[j + 1].riskScore) {
                    // swap
                    Client temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swaps++;
                    swapped = true;
                }
            }

            if (!swapped) break;
        }

        System.out.println("Bubble Sort (Ascending): " + Arrays.toString(arr));
        System.out.println("Swaps: " + swaps + "\n");
    }

    // 🔹 Insertion Sort (Descending by Risk + Balance)
    static void insertionSortDesc(Client[] arr) {

        for (int i = 1; i < arr.length; i++) {
            Client key = arr[i];
            int j = i - 1;

            while (j >= 0 && (
                    arr[j].riskScore < key.riskScore ||
                            (arr[j].riskScore == key.riskScore &&
                                    arr[j].accountBalance < key.accountBalance)
            )) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }

        System.out.println("Insertion Sort (Descending): " + Arrays.toString(arr) + "\n");
    }

    // 🔹 Top N High Risk Clients
    static void printTopRisks(Client[] arr, int topN) {
        System.out.print("Top " + topN + " High Risk Clients: ");

        for (int i = 0; i < Math.min(topN, arr.length); i++) {
            System.out.print(arr[i].name + "(" + arr[i].riskScore + ") ");
        }

        System.out.println("\n");
    }

    public static void main(String[] args) {

        // Sample Input
        Client[] clients = {
                new Client("clientC", 80, 5000),
                new Client("clientA", 20, 2000),
                new Client("clientB", 50, 3000)
        };

        System.out.println("Input Clients:");
        System.out.println(Arrays.toString(clients));
        System.out.println();

        // Bubble Sort (Ascending)
        Client[] bubbleArr = clients.clone();
        bubbleSortAsc(bubbleArr);

        // Insertion Sort (Descending)
        Client[] insertionArr = clients.clone();
        insertionSortDesc(insertionArr);

        // Top Risk Clients
        printTopRisks(insertionArr, 3);
    }
}