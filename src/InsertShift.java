import java.util.Scanner;
import java.util.Arrays;

public class InsertShift {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n = ");
        int n = sc.nextInt();
        int[] an = new int[n];

        System.out.print("Enter array: ");
        for (int i = 0; i < n; i++) {
            an[i] = sc.nextInt();
        }

        System.out.print("Enter position and value: ");
        int pos = sc.nextInt();
        int val = sc.nextInt();

        // Day 9 Logic: Right shift
        for (int i = n - 1; i > pos; i--) {
            an[i] = an[i - 1];
        }
        an[pos] = val;

        System.out.println("Output: " + Arrays.toString(an));
        sc.close();
    }
}
