import java.util.Scanner;

public class bill{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int loop = sc.nextInt();
        int data[] = new int[loop];
        int result = 0;

        for(int i = 0; i < data.length; i++) {
            data[i] = sc.nextInt();
        }

        for(int i = 0; i < data.length; i++) {
            int num = data[i];
            int total = 0;

            if(num >= 0 && num <= 150) {
                total += num * 3;
                if(num > 0 && num <= 50) {
                    total -= 50;
                }
            } else if (num > 150) {
                int keep = num - 150;
                total += keep * 5;
                total += 150 * 3;
            }
            if(total < 0) {
                total = 0;
            }
            result += total;
        }

        System.out.println(result);

        sc.close();
    }
}