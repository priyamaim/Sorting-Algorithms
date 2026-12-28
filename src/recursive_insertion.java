import java.util.Scanner;

public class recursive_insertion {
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
        insertion(arr,1,n);

        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
    }
    static void insertion(int[] arr,int i,int n){
        if(i==n)return;
        fun(arr,i);
        insertion(arr,i+1,n);
    }
    static void fun(int[] arr,int j){
        if(j==0)return;
        if(arr[j-1]>arr[j])swap(arr,j-1,j);
        fun(arr,j-1);
    }
    static void swap(int[] arr,int i,int j){
        arr[i]=arr[i]+arr[j];
        arr[j]=arr[i]-arr[j];
        arr[i]=arr[i]-arr[j];
    }
}
