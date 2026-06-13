import java.util.Scanner;

public class AlternateSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        for (int i = 1; i <= N; i++) {
            int value = 2 * i;

            if (i % 2 == 0)
                value = -value;

            System.out.print(value + " ");
        }
    }
}