import java.util.Scanner;

public class Q41 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        sc.close();
        if(num < 3) {
            System.out.println(num);
            return;
        }

        for(int i = 2; i <= num;) {
            if(num % i == 0) {
                num = num / i;
                System.out.print(i + (num == 1 ? "" : " x "));
            } else {
                i++;
            }
        }
    }
}
