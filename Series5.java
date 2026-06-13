import java.util.Scanner;

public class Series5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        int count = 0;
        int num = 1;

        while (count < N) {
            if (num % 4 != 0) {
                System.out.print(num * num + " ");
                count++;
            }
            num++;
        }
    }
}