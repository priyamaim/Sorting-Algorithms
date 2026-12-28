import java.util.Scanner;

public class recursive_selection {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the elements of the array to sort:");
        for (int i = 0; i < n; i++) {
            System.out.printf("Enter element %d: ", i + 1);
            arr[i] = sc.nextInt();
        }
        selection(arr,0,n);

        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
    }
    static void selection(int[] arr, int i, int n){
        if(i==n-1)return;
        int max=max(arr,0,n-i,0);;
        swap(arr,max,n-i-1);
        selection(arr,i+1,n);
    }
    static int max(int[] arr, int j, int n,int max){
        if(j==n)return max;
        if(arr[j]>arr[max])max=j;
        return max(arr,j+1,n,max);
    }
    static void swap(int[] arr,int i, int j){
        int temp =arr[i];
        arr[i]= arr[j];
        arr[j]=temp;
    }
}
