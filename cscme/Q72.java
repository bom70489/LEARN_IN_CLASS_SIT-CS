import java.util.Scanner;

public class Q72 {

    public static int stair(int n) {
        if (n <= 0) return 0;
        if (n <= 2) return 1;
        return stair(n - 1) + stair(n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println(stair(num));
        sc.close();
    }
}
