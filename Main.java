import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n1 = sc.nextInt();
        int n2 = sc.nextInt();

        int carry = 0;
        int count = 0;

        while (n1 > 0 || n2 > 0) {

            int dig1 = n1 % 10;
            int dig2 = n2 % 10;

            int sum = dig1 + dig2 + carry;

            if (sum > 9) {
                count++;
                carry = 1;
            } else {
                carry = 0;
            }

            n1 = n1 / 10;
            n2 = n2 / 10;
        }

        if (count == 0) {
            System.out.println("No carry operation");
        } else if (count == 1) {
            System.out.println("1 carry operation");
        } else {
            System.out.println(count + " carry operations");
        }
    }
}