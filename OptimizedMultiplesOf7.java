public class OptimizedMultiplesOf7 {
    public static void main(String[] args) {

        int count = 0;

        for (int k = 0; ; k++) {

            int num = 60 * k + 1;

            if (num % 7 == 0) {
                count++;

                if (count == 1 || count == 2 || count == 4) {
                    System.out.println(count + " -> " + num);
                }

                if (count == 4)
                    break;
            }
        }
    }
}