import java.util.Scanner;
import java.util.ArrayList;

public class Buggym {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        ArrayList<String> words = new ArrayList<>();

        for(int i = 0; i < num; i++) {
            words.add(sc.next());
        }

        for(int i = 0; i < words.size(); i++) {
            String currentword = words.get(i);
            StringBuilder sb = new StringBuilder();

            for(int j = 0; j < currentword.length(); j++) {
                if(j % 2 == 1) {
                    char add = currentword.toLowerCase().charAt(j);
                    sb.append(add);
                }
            }

            for(int k = 0; k < currentword.length(); k++) {
                if(k % 2 == 0) {
                    char add = currentword.toUpperCase().charAt(k);
                    sb.append(add);
                }
            } 

            System.out.print(sb.toString() + " ");
        }

        sc.close();
    } 
}
