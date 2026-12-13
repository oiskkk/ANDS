import java.util.Scanner;
public class Main {
    static long moveCount = 0;

    static void moveDisks(int n, char from, char to, char helper) {
        if (n == 0) {
            return;
        }

        moveDisks(n - 1, from, helper, to);

        System.out.println("disk " + n + ": " + from + " -> " + to);
        moveCount++;

        moveDisks(n - 1, helper, to, from);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        moveCount = 0;
        moveDisks(n, 'A', 'C', 'B');

        System.out.println(moveCount);
    }
}