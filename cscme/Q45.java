import java.util.Scanner;
import java.util.HashMap;

public class Q45 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Character , Integer> keep = new HashMap<>();
        String input = sc.nextLine();
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < input.length(); i++) {
            char add = input.charAt(i);
            add = Character.toLowerCase(add);
            int oldamount = keep.getOrDefault(add , 0);
            keep.put(add , oldamount + 1);
        }

        for(int i = 0; i < input.length(); i++) {
            char current = Character.toLowerCase(input.charAt(i));
            int value = keep.get(current);

            if(value > 1) {
                sb.append("-");
            } else {
                sb.append("*");
            }
        }

        System.out.println(sb.toString());

        sc.close();
    }   
}
