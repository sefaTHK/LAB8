
import java.util.Arrays;
import java.util.Scanner;

public class ChocolateDistribution {

    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    public static void merge(int[] arr, int left, int mid, int right) {
        int leftSize = mid - left + 1;
        int rightSize = right - mid;

        int[] leftArray = new int[leftSize];
        int[] rightArray = new int[rightSize];

        for (int i = 0; i < leftSize; i++) {
            leftArray[i] = arr[left + i];
        }

        for (int j = 0; j < rightSize; j++) {
            rightArray[j] = arr[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        while (i < leftSize && j < rightSize) {
            if (leftArray[i] <= rightArray[j]) {
                arr[k] = leftArray[i];
                i++;
            } else {
                arr[k] = rightArray[j];
                j++;
            }
            k++;
        }

        while (i < leftSize) {
            arr[k] = leftArray[i];
            i++;
            k++;
        }

        while (j < rightSize) {
            arr[k] = rightArray[j];
            j++;
            k++;
        }
    }

    public static int[] findMinDifference(int[] arr, int m) {
        int n = arr.length;

        if (m <= 0 || m > n) {
            return null;
        }

        mergeSort(arr, 0, n - 1);

        int minDifference = Integer.MAX_VALUE;
        int startIndex = 0;

        for (int i = 0; i <= n - m; i++) {
            int difference = arr[i + m - 1] - arr[i];

            if (difference < minDifference) {
                minDifference = difference;
                startIndex = i;
            }
        }

        int[] selectedPackets = new int[m];

        for (int i = 0; i < m; i++) {
            selectedPackets[i] = arr[startIndex + i];
        }

        return selectedPackets;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter total number of chocolate packets: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("The number of packets must be positive.");
            input.close();
            return;
        }

        int[] chocolates = new int[n];

        System.out.println("Enter the chocolates in each packet:");

        for (int i = 0; i < n; i++) {
            chocolates[i] = input.nextInt();
        }

        System.out.print("Enter number of students: ");
        int m = input.nextInt();

        if (m <= 0 || m > n) {
            System.out.println("Invalid number of students!");
            input.close();
            return;
        }

        int[] selectedPackets = findMinDifference(chocolates, m);

        System.out.println("Selected packets: "
                + Arrays.toString(selectedPackets));

        System.out.println("Minimum difference: "
                + (selectedPackets[m - 1] - selectedPackets[0]));

        input.close();
    }
}
