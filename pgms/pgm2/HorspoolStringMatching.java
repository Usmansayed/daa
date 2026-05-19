import java.util.Scanner;
import java.util.Arrays;

public class HorspoolStringMatching {

    static int SIZE = 256;

    // Build Shift Table
    static void buildShiftTable(String pattern, int[] table) {

        int m = pattern.length();

        // Default shift
        Arrays.fill(table, m);

        // Set shifts based on pattern
        for (int j = 0; j < m - 1; j++) {

            table[(int) pattern.charAt(j)] = m - j - 1;
        }
    }

    // Horspool Search Function
    static int horspool(String text, String pattern) {

        int n = text.length();
        int m = pattern.length();

        int[] table = new int[SIZE];

        buildShiftTable(pattern, table);

        int i = m - 1;

        while (i < n) {

            int k = 0;

            // Compare from right to left
            while (k < m && pattern.charAt(m - 1 - k) == text.charAt(i - k)) {

                k++;
            }

            // Pattern found
            if (k == m) {

                return i - m + 1;
            }

            // Shift pattern
            else {

                i += table[text.charAt(i)];
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // User input
        System.out.print("Enter text: ");
        String text = sc.nextLine();

        System.out.print("Enter pattern: ");
        String pattern = sc.nextLine();

        // Search pattern
        int result = horspool(text, pattern);

        // Output
        if (result != -1)

            System.out.println("Pattern found at index: " + result);

        else

            System.out.println(
                    "Pattern not found");

        sc.close();
    }
}
