import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public class Q49 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Character , Integer> keep_word = new HashMap<>();
        String words = sc.nextLine();

        for(int i = 0; i < words.length(); i++) {
            if(Character.isLetter(words.charAt(i))) {
                char add = words.charAt(i);
                add = Character.toLowerCase(add);
                int currentCount = keep_word.getOrDefault(add , 0);
                keep_word.put(add , currentCount + 1);
            }
        }

        boolean isogram = true;

        for(Map.Entry<Character , Integer> entry : keep_word.entrySet()) {
            int value = entry.getValue();

            if(value > 1) {
                isogram = false;
                break;
            }
        }

        if(isogram) {
            System.out.println(words + " is an isogram");
        } else {
            System.out.println(words + " is not an isogram");
        }

        sc.close();
    }
}
