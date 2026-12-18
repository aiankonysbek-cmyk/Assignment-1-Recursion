import java.util.Scanner;

public class Task6 {
    static long calls = 0;
    static long moves = 0;

    static void hanoi(int n, char from, char to, char aux) {
        calls++;

        if (n == 0) {
            return;
        }

        hanoi(n - 1, from, aux, to);

        System.out.println("disk " + n + ": " + from + " -> " + to);
        moves++;

        hanoi(n - 1, aux, to, from);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n < 0 || n > 20) {
            System.out.println("Invalid or too large input");
            sc.close();
            return;
        }

        hanoi(n, 'A', 'C', 'B');

        System.out.println("Moves: " + moves);
        System.out.println("Calls: " + calls);

        sc.close();
    }
}