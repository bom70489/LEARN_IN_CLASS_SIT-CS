import java.util.Scanner;

public class Q71 {

    static long Binary(long num) {
        if(num == 0) {
            return 0;
        }
        return (num % 2) + 10 * Binary(num / 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System .in);
        long num = sc.nextLong();
        System.out.println(Binary(num));
        sc.close();
    }
}
 