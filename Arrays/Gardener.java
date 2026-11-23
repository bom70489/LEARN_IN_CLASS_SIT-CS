import java.util.Scanner;

public class Gardener {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int column = sc.nextInt();
        int days = sc.nextInt();

        int field[][] = new int[row][column];
    
        for(int d = 0; d < days; d++) {
            int rc = sc.nextInt();
            int cc = sc.nextInt();

            // keep nextDay
            int temp[][] = new int[row][column];

            // start from loop 2
            for(int r = 0; r < row; r++) {
                for(int c = 0; c < column; c++) {
                    if(field[r][c] == 1) {

                        // if It dupicate in select. 
                        temp[r][c] = 1;

                        // top
                        if(r - 1 >= 0) temp[r - 1][c] = 1;
                        // bottom
                        if(r + 1 < row) temp[r + 1][c] = 1;
                        // right
                        if(c + 1 < column) temp[r][c + 1] = 1;
                        // left
                        if(c - 1 >= 0) temp[r][c - 1] = 1;
                    }
                }
            }
        
            temp[rc][cc] = 1;

            field = temp;
        }

        int countgrass = 0;

        for(int r = 0; r < field.length; r++) {
            for(int c = 0; c < field[r].length; c++) {
                if(field[r][c] == 1) {
                    countgrass++;
                }
            }
        }

        System.out.println(countgrass);

        sc.close();
    }
}
