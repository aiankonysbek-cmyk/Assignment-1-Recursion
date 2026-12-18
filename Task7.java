import java.util.Scanner;

public class Task7 {
    static long calls = 0;
    static long count = 0;

    static void generate(int n, String s) {
        calls++;

        if (s.length() == n) {
            System.out.println(s);
            count++;
            return;
        }

        generate(n, s + "a");

        if (s.isEmpty() || s.charAt(s.length() - 1) != 'b') {
            generate(n, s + "b");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n < 0 || n > 20) {
            System.out.println("Invalid or too large input");
            sc.close();
            return;
        }

        generate(n, "");

        System.out.println("Strings: " + count);
        System.out.println("Calls: " + calls);

        sc.close();
    }
}