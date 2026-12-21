
public class Task1_Searching {

    // Linear Search
    static int linearSearch(int arr[], int target) {
        int comparisons = 0;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;

            if (arr[i] == target) {
                return comparisons;
            }
        }

        return comparisons;
    }

    // Binary Search
    static int binarySearch(int arr[], int target) {
        int low = 0;
        int high = arr.length - 1;
        int comparisons = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            comparisons++;

            if (arr[mid] == target) {
                return comparisons;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return comparisons;
    }

    public static void main(String[] args) {

        int n = 100000;
        int arr[] = new int[n];

        // Generate sorted transaction IDs
        for (int i = 0; i < n; i++) {
            arr[i] = 1001 + i;
        }

        // Linear Search comparisons
        int linearBest = linearSearch(arr, arr[0]);
        int linearWorst = linearSearch(arr, arr[n - 1]);

        // Average successful Linear Search comparisons
        double linearAverage = (n + 1) / 2.0;

        // Binary Search comparisons
        int binaryBest = binarySearch(arr, arr[n / 2]);

        long totalComparisons = 0;
        int binaryWorst = 0;

        // Test every transaction ID for Binary Search
        for (int i = 0; i < n; i++) {
            int count = binarySearch(arr, arr[i]);

            totalComparisons += count;

            if (count > binaryWorst) {
                binaryWorst = count;
            }
        }

        double binaryAverage = (double) totalComparisons / n;

        // Display results
        System.out.println("TOTAL TRANSACTIONS: " + n);

        System.out.println("\nLINEAR SEARCH");
        System.out.println("Best Case: " + linearBest);
        System.out.println("Average Case: " + linearAverage);
        System.out.println("Worst Case: " + linearWorst);

        System.out.println("\nBINARY SEARCH");
        System.out.println("Best Case: " + binaryBest);
        System.out.println("Average Case: " + binaryAverage);
        System.out.println("Worst Case: " + binaryWorst);
    }
}
