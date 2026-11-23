import java.util.Scanner;

public class Q52 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String word = sc.nextLine();
        StringBuilder sb = new StringBuilder();
        
        if(word.length() % 2 == 0) {
            for(int i = word.length() / 2 - 1; i >= 0; i--) {
                sb.append(word.charAt(i));
            }
            for(int j = word.length() - 1; j >= word.length() / 2; j--) {
                sb.append(word.charAt(j));
            }
        } else {
            for(int i = word.length() / 2 - 1; i >= 0; i--) {
                sb.append(word.charAt(i));
            }
            sb.append(word.charAt(word.length() / 2));
            for(int j = word.length() - 1; j >= word.length() / 2 + 1; j--) {
                sb.append(word.charAt(j));
            }
        }

        System.out.println(sb.toString());

        sc.close();
    }    
}
