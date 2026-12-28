import java.util.Scanner;

public class CountOddDigit {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter The Number: ");
    int n = sc.nextInt();
    int count = 0;
    while (n > 0) {
      int rem = n % 10;
      if (rem % 2 == 0) {
        count += 1;
      }
      n = n / 10;

    }
    System.out.println("Count of Odd Digit: " + count);
  }

}
