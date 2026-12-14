import java.util.*;

public class BinaryButterfly {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();

      for (int i = 1; i < n; i++) {
        printBinary(i);
        printSpaces(2 * (n - i) - 1);
        printBinary(i);
        System.out.println();
      }

      printBinary(2 * n - 1);
      System.out.println();

      for (int i = n - 1; i >= 1; i--) {
        printBinary(i);
        printSpaces(2 * (n - i) - 1);
        printBinary(i);
        System.out.println();
      }
      sc.close();
    }

    private static void printBinary(int length) {
      for (int i = 1; i <= length; i++) {
        System.out.print(i % 2);
      }
    }

    private static void printSpaces(int count) {
      for (int i = 0; i < count; i++) {
        System.out.print(" ");
      }
    }
}