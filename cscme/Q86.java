import java.util.Scanner;

public class Q86 {

    public static int multipy(int num1 , int num2) {
        if(num2 == 0) {
            return 0;
        }
        return num1 + multipy(num1 , num2 - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int top = sc.nextInt();
        int bottom = sc.nextInt();
        System.out.println(multipy(top, bottom));
        sc.close();
    }
}
