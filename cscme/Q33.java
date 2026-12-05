import java.util.Scanner;

public class Q33 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int loop = num - 1;

        for(int i = 1; i <= loop; i++) {
            System.out.println("-".repeat(num - i) + "*".repeat(2 * i - 1) + "-".repeat(num - i));
        }
        
        System.out.println("*".repeat(num * 2 - 1));
        
        for(int i = 1; i <= loop; i++) {
            System.out.println("-".repeat(i) + "*".repeat(2 * (num - i) - 1) + "-".repeat(i));
        }


        sc.close();
    }
}
