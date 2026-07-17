import java.util.Scanner;

public class DecimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int num = sc.nextInt();
        StringBuilder binary = new StringBuilder();

        if (num == 0) {
            binary.append("0");
        }
        int n = num;
        while (n > 0) {
            binary.insert(0, n % 2);
            n = n / 2;
        }

        System.out.println("Binary equivalent = " + binary);
    }
}
