import java.util.Scanner;

public class CountNegativeNonNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int negCount = 0, nonNegCount = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            int num = sc.nextInt();
            if (num < 0) {
                negCount++;
            } else {
                nonNegCount++;
            }
        }

        System.out.println("Negative numbers: " + negCount);
        System.out.println("Non-negative numbers: " + nonNegCount);
    }
}
