public class pattern {
    public static void main(String[] args) {
        int n = 5;

        for (int i = 0; i < n; i++) {

            // Left part
            for (char ch = 'A'; ch <= 'E' - i; ch++) {
                System.out.print(ch);
            }

            // Spaces
            for (int j = 0; j < 2 * i - 1; j++) {
                System.out.print(" ");
            }

            // Right part
            for (char ch = (char) ('E' - i); ch >= 'A'; ch--) {
                if (i == 0 && ch == 'E') continue; // avoid repeating E in first row
                System.out.print(ch);
            }

            System.out.println();
        }
    }
}