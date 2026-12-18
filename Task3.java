import java.util.Scanner;

public class Task3 {
    static int calls1 = 0;
    static int calls2 = 0;

    static long power1(long a, int n, int m) {
        calls1++;

        if (n == 0) {
            return 1 % m;
        }

        return (a * power1(a, n - 1, m)) % m;
    }

    static long power2(long a, int n, int m) {
        calls2++;

        if (n == 0) {
            return 1 % m;
        }

        long half = power2(a, n / 2, m);
        long result = (half * half) % m;

        if (n % 2 == 1) {
            result = (result * a) % m;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int n = sc.nextInt();
        int m = sc.nextInt();

        if (n < 0 || m <= 0) {
            System.out.println("Invalid input");
            sc.close();
            return;
        }

        long base = Math.floorMod(a, m);

        try {
            System.out.println("Power 1: " + power1(base, n, m));
        } catch (StackOverflowError e) {
            System.out.println("Power 1: Stack overflow");
        }

        System.out.println("Calls 1: " + calls1);
        System.out.println("Power 2: " + power2(base, n, m));
        System.out.println("Calls 2: " + calls2);

        sc.close();
    }
}