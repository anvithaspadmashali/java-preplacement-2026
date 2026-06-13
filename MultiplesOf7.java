public class MultiplesOf7 {
    public static void main(String[] args) {

        int count = 0;
        int position = 1;

        for (int num = 7; ; num += 7) {

            if (num % 2 == 1 &&
                num % 3 == 1 &&
                num % 4 == 1 &&
                num % 5 == 1 &&
                num % 6 == 1) {

                if (position == 1 || position == 2 || position == 4) {
                    System.out.println(position + " -> " + num);
                }

                position++;

                if (position > 4)
                    break;
            }
        }
    }
}