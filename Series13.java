import java.util.Scanner;

public class Series13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        int term = 4;
        int d1 = 3;
        int d2 = 3;

        if (N >= 1)
            System.out.print(term + " ");

        for (int i = 2; i <= N; i++) {
            term += d1;
            System.out.print(term + " ");

            int next = d1 + d2;
            d1 = d2;
            d2 = next;
        }
    }
}