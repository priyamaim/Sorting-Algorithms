import java.util.Scanner;

public class Selection_sort{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the elements of the array to sort:");
        for (int i = 0; i < n; i++) {
            System.out.printf("Enter element %d: ", i + 1);
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n - 1; i++) {
            int max = 0;
            for (int j = 1; j < n - i; j++) {
                if (arr[max] < arr[j]) {
                    max = j;
                }
            }
            int temp = arr[n - i - 1];
            arr[n - i - 1] = arr[max];
            arr[max] = temp;
        }

        System.out.print("The sorted array is: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
