import java.util.*;

public class Assignment29 {
    static double Average(int grades[], int sz) {
        int sum = 0;
        for (int i = 1; i <= sz; i++) {
            sum += grades[i];
        }
        double avg = (double) sum / sz;
        return avg;
    }

    public static void main(String[] args) {
        int grades[] = new int[20];
        int i;
        Scanner s = new Scanner(System.in);
        for (i = 1; i <= 20; i++) {
            grades[i] = s.nextInt();
            if (grades[i] == -1)
                break;
        }
        
        System.out.println("Average is: " + Average(grades, i - 1));
        
    }
}
