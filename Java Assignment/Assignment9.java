import java.util.*;

public class Assignment9 {
    public static void main(String[] args) {
        int counter = 0, number, largest = 0;
        Scanner s = new Scanner(System.in);
        System.out.print("Enter 10 integer number: ");
        while (counter < 10) {
            number = s.nextInt();
            if (number >= largest)
                largest = number;
            counter++;
        }
        System.out.println("Largest number is: " + largest);
        s.close();
    }
}