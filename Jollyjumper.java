import java.util.*;

public class Jollyjumper {

    public static boolean isJolly(int[] arr, int n) {

        if (n == 1)
            return true;

        boolean[] diffSet = new boolean[n];

        for (int i = 1; i < n; i++) {

            int d = Math.abs(arr[i] - arr[i - 1]);

            if (d == 0 || d >= n || diffSet[d]) {
                return false;
            }

            diffSet[d] = true;
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (sc.hasNextInt()) {

            int n = sc.nextInt();

            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            if (isJolly(arr, n)) {
                System.out.println("Jolly");
            } else {
                System.out.println("Not Jolly");
            }
        }
    }
}