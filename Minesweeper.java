import java.util.*;

public class Minesweeper {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n, m;

        System.out.print("Enter number of rows and columns: ");
        n = sc.nextInt();
        m = sc.nextInt();

        char[][] grid = new char[m][n];
        char[][] result = new char[m][n];

        System.out.println("Enter the grid:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                grid[i][j] = sc.next().charAt(0);
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid[i][j] == '*') {
                    result[i][j] = '*';
                } else {
                    int count = 0;

                    for (int x = -1; x <= 1; x++) {
                        for (int y = -1; y <= 1; y++) {

                            int ni = i + x;
                            int nj = j + y;

                            if (ni >= 0 && ni < n && nj >= 0 && nj < m) {
                                if (grid[ni][nj] == '*') {
                                    count++;
                                }
                            }
                        }
                    }

                    result[i][j] = (char)(count + '0');
                }
            }
        }

        System.out.println("\nResult:");

        for (int i = 0; i < n; i++) {
            System.out.println(new String(result[i], 0, m));
        }

        sc.close();
    }
}