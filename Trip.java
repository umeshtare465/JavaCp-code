import java.util.Scanner;

public class Trip {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextInt()) {
            int n = sc.nextInt();
            if (n == 0) break;

            long[] expensesInCents = new long[n];
            long totalCents = 0;

            for (int i = 0; i < n; i++) {
                double amount = sc.nextDouble();
                expensesInCents[i] = Math.round(amount * 100);
                totalCents += expensesInCents[i];
            }

            long avgCents = totalCents / n;
            long extraCents = totalCents % n;
            
            long give = 0;
            long receive = 0;

            for (int i = 0; i < n; i++) {
                if (expensesInCents[i] < avgCents) {
                    receive += avgCents - expensesInCents[i];
                } else if (expensesInCents[i] > avgCents) {
                    // Those who spent more than average might keep 1 extra cent
                    // because the total doesn't divide perfectly.
                    give += expensesInCents[i] - avgCents;
                }
            }
            
           
            if (give > receive) {
              
                System.out.printf("$%.2f\n", (give - extraCents) / 100.0);
            } else {
               
                System.out.printf("$%.2f\n", receive / 100.0);
            }
        }
        sc.close();
    }
}
