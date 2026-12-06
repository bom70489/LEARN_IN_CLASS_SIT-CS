import java.util.Scanner;

public class Q73 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        String surname = sc.next();

        System.out.printf("Hello, %s %s.\nWelcome to Do or Die exam." , name , surname);

        sc.close();
    }
}
