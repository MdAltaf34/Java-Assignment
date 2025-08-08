import java.util.*;

public class Assignment18 {
    static int find_max(int arr[], int n) {
        if (n == 1)
            return arr[0];
        return Math.max(arr[n - 1], find_max(arr, n - 1));
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n;
        System.out.print("Array size:");
        n = s.nextInt();
        int arr[] = new int[n];
        System.out.print("Enter the array elements:");
        for (int i = 0; i < n; i++)
            arr[i] = s.nextInt();
        System.out.println("Maximum element is: " + find_max(arr, n));
        s.close();
    }
}