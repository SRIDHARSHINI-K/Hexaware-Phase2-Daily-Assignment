
import java.time.LocalDate;

class Transaction {
    int transactionId;
    LocalDate postingDate;

    Transaction(int id, String date) {
        transactionId = id;
        postingDate = LocalDate.parse(date);
    }
}

public class Task2_Sorting {

    // Display transactions
    static void display(Transaction arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(
                arr[i].transactionId + " - " + arr[i].postingDate
            );
        }
    }

    // Insertion Sort
    static void insertionSort(Transaction arr[]) {
        for (int i = 1; i < arr.length; i++) {
            Transaction key = arr[i];
            int j = i - 1;

            while (j >= 0 &&
                arr[j].postingDate.isAfter(key.postingDate)) {

                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }

    // Merge Sort
    static void mergeSort(Transaction arr[], int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    // Merge two sorted parts
    static void merge(Transaction arr[], int left,
                      int mid, int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        Transaction L[] = new Transaction[n1];
        Transaction R[] = new Transaction[n2];

        for (int i = 0; i < n1; i++)
            L[i] = arr[left + i];

        for (int j = 0; j < n2; j++)
            R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {

            // <= ensures stability
            if (!L[i].postingDate.isAfter(R[j].postingDate)) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    public static void main(String[] args) {

        Transaction original[] = {
            new Transaction(101, "2026-12-20"),
            new Transaction(102, "2026-12-18"),
            new Transaction(103, "2026-12-20"),
            new Transaction(104, "2026-12-19"),
            new Transaction(105, "2026-12-17")
        };

        Transaction insertionData[] = original.clone();
        Transaction mergeData[] = original.clone();

        System.out.println("Original Transactions:");
        display(original);

        insertionSort(insertionData);

        System.out.println("\nInsertion Sort:");
        display(insertionData);

        mergeSort(mergeData, 0, mergeData.length - 1);

        System.out.println("\nMerge Sort:");
        display(mergeData);
    }
}
