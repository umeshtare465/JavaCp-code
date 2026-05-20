import java.util.*;

public class Wertyu {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String keyboard =
                "`1234567890-=QWERTYUIOP[]\\ASDFGHJKL;'ZXCVBNM,./";

        String s = sc.nextLine();
        s = s.toUpperCase();

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == ' ') {
                System.out.print(" ");
            } else {

                int idx = keyboard.indexOf(s.charAt(i));
                System.out.print(keyboard.charAt(idx - 1));
            }
        }
    }
}