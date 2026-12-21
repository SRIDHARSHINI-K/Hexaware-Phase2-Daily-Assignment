
public class Task5_DivideConquer {

    // Brute Force Approach
    static void bruteForce(int[] arr) {

        int min = arr[0];
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] < min) {
                min = arr[i];
            }

            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Brute Force Approach:");
        System.out.println("Minimum Amount: " + min);
        System.out.println("Maximum Amount: " + max);
    }

    // Divide and Conquer Approach
    static int[] divideConquer(int[] arr, int low, int high) {

        int[] result = new int[2];

        // Base case
        if (low == high) {
            result[0] = arr[low]; // Minimum
            result[1] = arr[low]; // Maximum
            return result;
        }

        // Divide
        int mid = (low + high) / 2;

        // Conquer
        int[] left = divideConquer(arr, low, mid);
        int[] right = divideConquer(arr, mid + 1, high);

        // Combine
        result[0] = Math.min(left[0], right[0]);
        result[1] = Math.max(left[1], right[1]);

        return result;
    }

    public static void main(String[] args) {

        int[] amounts = {500, 1200, 300, 2500, 800, 150, 1800};

        bruteForce(amounts);

        int[] result = divideConquer(amounts, 0, amounts.length - 1);

        System.out.println("\nDivide and Conquer Approach:");
        System.out.println("Minimum Amount: " + result[0]);
        System.out.println("Maximum Amount: " + result[1]);
    }
}
