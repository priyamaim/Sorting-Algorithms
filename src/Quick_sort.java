import java.util.Scanner;

public class Quick_sort {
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
        quick(arr,0,n-1);

        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
    }
    static void quick(int[] arr, int low,int high){
        if(low<high){
            int pivotindex=partision(arr,low,high);
            quick(arr,low,pivotindex-1);
            quick(arr,pivotindex+1,high);
        }
    }
    static int partision(int[] arr,int low, int high){
        int i=low;
        for(int j=low;j<high;j++){
            if(arr[j]<arr[high]){//assuming high as pivot index.
                swap(arr,i,j);
                i++;
            }
        }
        swap(arr,high,i);
        return i;//actual pivot index.
    }
    static void swap(int[] arr, int i,int j){
        int temp= arr[i];
        arr[i]= arr[j];
        arr[j]=temp;
    }
}
