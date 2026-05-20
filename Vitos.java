import java.util.*;
import java.util.Arrays;

public class Vitos {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int r = sc.nextInt();

            int[] streets = new int[r];

            for (int i = 0; i < r; i++) {
                streets[i] = sc.nextInt();
            }

            Arrays.sort(streets);

            int median = streets[r / 2];

            int total = 0;

            for (int i = 0; i < r; i++) {
                total += Math.abs(streets[i] - median);
            }

            System.out.println(total);
        }
    }
}