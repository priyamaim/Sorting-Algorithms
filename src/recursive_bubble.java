import java.util.Scanner;

public class recursive_bubble {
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
        bubble(arr,0,n);

        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
    }
    static void bubble(int[] arr,int i,int n){
       if(i==n-1)return;
       adjacent(arr,1,n);
        bubble(arr,i+1,n);
    }
    static void adjacent(int[] arr,int j,int n){
        if(j==n)return;
        if(arr[j]<arr[j-1])swap(arr,j,j-1);
        adjacent(arr,j+1,n);
    }
    static void swap(int[] arr,int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
}
