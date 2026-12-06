import java.util.Scanner;

public class Q87 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String num = sc.next();
        int result = 0;
        for(int i = 0; i < num.length(); i++) {
            char cast_string = num.charAt(i);
            int cast_num = cast_string - '0';
            result += cast_num;
        }

        System.out.println(result);

        sc.close();
    }
}
