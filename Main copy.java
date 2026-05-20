import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int i = sc.nextInt();
        int j = sc.nextInt();

       
        if (i > j) {
            int temp = i;
            i = j;
            j = temp;
        }

        int max = 0;

        for (int num = i; num <= j; num++) {
            int n = num;        
            int count = 1;

            while (n != 1) {
                if (n % 2 == 0) {
                    n = n / 2;
                } else {
                    n = 3 * n + 1;
                }
                count++;
            }

            if (count > max) {
                max = count;
            }
        }

        System.out.println(i + " " + j + " " + max);
    }
}