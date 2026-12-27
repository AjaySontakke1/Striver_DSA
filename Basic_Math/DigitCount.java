import java.util.Scanner;

public class DigitCount {

    int CountDigit(int n) {
        int count = 0;

        while (n > 0) {
            n = n / 10;
            count++;
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Number");
        int n = sc.nextInt();

        DigitCount c = new DigitCount();

        System.out.println("Total Digits: " + c.CountDigit(n));
    }
}