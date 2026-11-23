import java.util.Scanner;
public class Q137 {
    public static String numString(int n) {
        // expect output 4444333221223334444

        if(n <= 0) {
            return "";
        }

        if(n == 1) {
            return "1";
        }

        String current = String.valueOf(n).repeat(n);
        return current + numString(n - 1) + current;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(numString(n));
        sc.close();
    }

}
