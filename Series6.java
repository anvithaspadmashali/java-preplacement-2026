import java.util.Scanner;

public class Series6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        int[] arr = {1, 4, 7, 12, 23};

        for (int i = 0; i < N && i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}