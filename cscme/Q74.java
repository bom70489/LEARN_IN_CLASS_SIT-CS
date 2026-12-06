import java.util.Scanner;

public class Q74 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        String surname = sc.next();
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < name.length(); i++) {
            if(i == 0) {
                sb.append(Character.toUpperCase(name.charAt(i)));
            } else {
                sb.append(Character.toLowerCase(name.charAt(i)));
            }
        }

        sb.append(" ");

        for(int i = 0; i < surname.length(); i++) {
            if(i == 0) {
                sb.append(Character.toUpperCase(surname.charAt(i)));
            } else {
                sb.append(Character.toLowerCase(surname.charAt(i)));
            }
        }

        System.out.println(sb.toString());
        
        sc.close();
    }
}
