import java.util.Scanner;

public class Q74short {

    public static String cast(String word) {
        if(word == null || word.isEmpty()) {
            return "";
        }
        return word.substring(0 , 1).toUpperCase() + word.substring(1).toLowerCase();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        String surname = sc.next();
        System.out.println(cast(name) + " " + cast(surname));
        sc.close();
    }
}
