import java.util.Scanner;

public class Series12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        int term = 2;
        int diff = 1;

        for (int i = 1; i <= N; i++) {
            System.out.print(term + " ");

            term += diff;
            diff += 3;
        }
    }
}