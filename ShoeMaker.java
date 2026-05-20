import java.util.*;

public class ShoeMaker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        long[][] jobs = new long[n][3];

        for (int i = 0; i < n; i++) {

            jobs[i][0] = sc.nextLong();
            jobs[i][1] = sc.nextLong();
            jobs[i][2] = i + 1;
        }

        Arrays.sort(jobs, (a, b) -> {

            long val1 = a[0] * b[1];
            long val2 = b[0] * a[1];

            if (val1 > val2)
                return -1;
            else if (val1 < val2)
                return 1;
            else
                return Long.compare(a[2], b[2]);
        });

        for (int i = 0; i < n; i++) {

            System.out.print(jobs[i][2]);

            if (i != n - 1) {
                System.out.print(" ");
            }
        }

        System.out.println();
    }
}