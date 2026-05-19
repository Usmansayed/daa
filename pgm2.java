import java.util.*;

public class pgm2 {

    static final int SIZE = 256;

    static void buildShiftTable(String pattern, int[] table){
        int m = pattern.length();
        Arrays.fill(table, m);
        for (int j=0;j<m-1;j++) table[(int)pattern.charAt(j)] = m-j-1;
    }

    static int horspool(String text, String pattern){
        int n=text.length(), m=pattern.length();
        int[] table = new int[SIZE];
        buildShiftTable(pattern, table);
        int i = m-1;
        while (i<n){ int k=0; while (k<m && pattern.charAt(m-1-k)==text.charAt(i-k)) k++; if (k==m) return i-m+1; else i += table[text.charAt(i)]; }
        return -1;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: "); String text = sc.nextLine();
        System.out.print("Enter pattern: "); String pattern = sc.nextLine();
        int result = horspool(text, pattern);
        if (result != -1) System.out.println("Pattern found at index: "+result);
        else System.out.println("Pattern not found");
        sc.close();
    }
}
