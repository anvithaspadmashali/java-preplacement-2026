import java.util.Scanner;

public class Series7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        int term = 1;

        for (int i = 1; i <= N; i++) {
            System.out.print(term + " ");

            if (i % 4 == 0)
                term += 8;
            else
                term += 4;
        }
    }
}