import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        for (int i = 0; i < t; i++) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();

            int diff = Math.abs(a - b);
            int operations = diff / 10;

            if (diff % 10 != 0) {
                operations++;
            }

            System.out.println(operations);
        }

        scanner.close();
    }
}