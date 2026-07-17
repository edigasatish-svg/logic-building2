import java.util.Scanner;

public class FrequencyOfMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        int[] marks = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks of student " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }

        System.out.print("Enter marks value to find frequency: ");
        int value = sc.nextInt();
        int freq = 0;

        for (int i = 0; i < n; i++) {
            if (marks[i] == value) {
                freq++;
            }
        }

        System.out.println("Frequency of " + value + " = " + freq);
    }
}
