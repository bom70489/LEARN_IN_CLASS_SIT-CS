import java.util.Scanner;
import java.util.ArrayList;

public class Q43 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String coins = sc.nextLine();
        String data[] = coins.split(" ");
        ArrayList<Long> sorts = new ArrayList<>();

        for(int i = 0; i < data.length; i++) {
           long add_num = Long.parseLong(data[i]);  
           sorts.add(add_num);
        }

        sorts.sort(null);

        long mediem = sorts.get(sorts.size() / 2);

        long totalAction = 0;

        for(long coin : sorts) {
            totalAction += Math.abs(coin - mediem);
        }

        System.out.println(totalAction);
        sc.close();
    }
}
