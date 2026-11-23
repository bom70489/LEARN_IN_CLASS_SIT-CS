import java.util.Scanner;

public class RubikFinal {
  public static void main(String[] args){
      Scanner sc = new Scanner(System.in);
      Rubik rubik = new Rubik();
      int time = sc.nextInt();
      for(int i = 0; i < time; i++) {
        String rotate = sc.next().toLowerCase();
        int position = sc.nextInt();
        rubik.rotate(rotate, position);
      }
      sc.close();    

      rubik.showinfo();
  }
}

class Rubik {
  int[][][] rubik = {
    	  {   {1,2,3},
            {4,5,6},
            {7,8,9} 
        },
        {   {10,11,12},
            {13,14,15},
            {16,17,18}
        },
        {   {19,20,21},
            {22,23,24},
            {25,26,27}
        }
        };

        public void up(int position) {
            int size = rubik.length;
            int temp[][] = new int[size][size];

            for(int layer = 0; layer < size; layer++) {
              for(int row = 0; row < size; row++) {
                  temp[layer][row] = rubik[row][size - 1 - layer][position];
              }
            }

            for(int layer = 0; layer < size; layer++) {
              for(int row = 0; row < size; row++) {         
                  rubik[layer][row][position] = temp[layer][row]; 
              }
            }
        }

        public void down(int position) {
           int size = rubik.length;
           int temp[][] = new int[size][size];

           for(int layer = 0; layer < size; layer++) {
            for(int row = 0; row < size; row++) {
              temp[layer][row] = rubik[size - 1 - row][layer][position];
            }
           }

           for(int layer = 0; layer < size; layer++) {
            for(int row = 0; row < size; row++) {
               rubik[layer][row][position] = temp[layer][row];
            }
           }

        }

        public void right(int position) {
          int size = rubik.length;
          int temp[][] = new int[size][size];

          for(int layer = 0; layer < size; layer++) {
            for(int column = 0; column < size; column++) {
                temp[layer][column] = rubik[size - 1 - column][position][layer];
            }
          }

          for(int layer = 0; layer < size; layer++) {
            for(int column = 0; column < size; column++) {
                rubik[layer][position][column] = temp[layer][column];
            }
          }

        }

        public void left(int position) {
          int size = rubik.length;
          int temp[][] = new int[size][size];

          for(int layer = 0; layer < size; layer++) {
            for(int column = 0; column < size; column++) {
                temp[layer][column] = rubik[column][position][size - 1 - layer];
            }
          }

          for(int layer = 0; layer < size; layer++) {
            for(int column = 0; column < size; column++) {
                rubik[layer][position][column] = temp[layer][column]; 
            }
          } 

        }

        public void rotate(String rotate , int position) {
          switch(rotate) {
            case "up" :
                  up(position);
                  break;
            case "down" :
                  down(position);
                  break;  
            case "right" :
                  right(position);
                  break;
            case "left" : 
                  left(position);
                  break;
          }
        }

        public void showinfo() {
          for(int row = 0; row < rubik.length; row++) {
            for(int column = 0; column < rubik[row].length; column++) {
               System.out.print(rubik[0][row][column] + " ");
            }
            System.out.println();
          }
        } 
}