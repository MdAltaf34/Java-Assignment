import java.util.*;

public class Assignment19 {
    static int fib_recursive(int arr[], int n) {
        if (n == 0||n==1)
            return n;
        return fib_recursive(arr, n - 1) + fib_recursive(arr, n - 2);
    }

    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        System.out.print("how many Fibonacci number you want to see?");
        int n = s.nextInt();
        int arr[] = new int[n];
        arr[0] = 0;
        arr[1] = 1;
        for (int i = 2; i < n; i++) {
            arr[i] = fib_recursive(arr, i);
        }
        for (int i = 0; i < n; i++)
            System.out.printf("%d ", arr[i]);
      s.close();
    }
}
