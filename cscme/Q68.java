import java.util.Scanner;

public class Q68 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        String words[] = new String[num];
        int maxleng = 0;

        for(int i = 0; i < num; i++) {
            words[i] = sc.next();
            if(words[i].length() > maxleng) {
                maxleng = words[i].length();
            }
        }

        for(int row = 0; row < maxleng; row++) {
            for(int col = 0; col < num; col++) {
                if(row < words[col].length()) {
                    System.out.print(words[col].charAt(row) + " ");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }


        sc.close();

    }
}
