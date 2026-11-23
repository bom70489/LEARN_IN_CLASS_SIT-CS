import java.util.Scanner;

public class Buygym2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int column = sc.nextInt();
        int data[][] = new int[row][column];

        int click = sc.nextInt();
        for(int i = 0; i < click; i++) {
            int r = sc.nextInt();
            int c = sc.nextInt();

            // middle
            if (r >= 0 && r < row && c >= 0 && c < column) {
                data[r][c]++;
            }
            // top
            if (r - 1 >= 0 && c >= 0 && c < column && r < row) {
                data[r - 1][c]++;
            }
            // bottom
            if (r + 1 < row && c >= 0 && c < column) {
                data[r + 1][c]++;
            }
            // left
            if (r >= 0 && r < row && c - 1 >= 0 && c < column) {
                data[r][c - 1]++;
            }
            // right
            if (r >= 0 && r < row && c + 1 < column) {
                data[r][c + 1]++;
            }
        }

        for(int i = 0; i < row; i++) {
            for(int j = 0; j < column; j++) {
                System.out.print(data[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
