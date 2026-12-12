import java.util.Scanner;

public class Main {
    static long calls = 0;

    static int max(int[] a, int index) {
        calls++;
        if (index == a.length - 1) return a[index];
        int restMax = max(a, index + 1);
        return Math.max(a[index], restMax);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        calls = 0;
        System.out.println(max(a, 0));
    }
}