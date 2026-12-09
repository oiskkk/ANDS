import java.util.Scanner;

public class Main {
    static long calls = 0;

    static int sumDigits(int n, int b) {
        calls++;
        if (n == 0) return 0;
        return (n % b) + sumDigits(n / b, b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int b = sc.nextInt();

        calls = 0;
        int result = sumDigits(n, b);
        System.out.println(result);
    }
}