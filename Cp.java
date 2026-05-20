import java.util.*;

public class Cp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (sc.hasNextLine()) {

            String a = sc.nextLine();

            if (!sc.hasNextLine()) {
                break;
            }

            String b = sc.nextLine();

            int[] countA = new int[26];
            int[] countB = new int[26];

            for (char c : a.toCharArray()) {
                countA[c - 'a']++;
            }

            for (char c : b.toCharArray()) {
                countB[c - 'a']++;
            }

            StringBuilder result = new StringBuilder();

            for (int i = 0; i < 26; i++) {

                int min = Math.min(countA[i], countB[i]);

                for (int j = 0; j < min; j++) {
                    result.append((char) (i + 'a'));
                }
            }

            System.out.println(result.toString());
        }
    }
}