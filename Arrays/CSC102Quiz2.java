import java.util.LinkedList;
import java.util.Scanner;

public class CSC102Quiz2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<Integer> numbers = new LinkedList<>();
        int number = sc.nextInt();

        for(int i = 0; i < number; i++) {
            int num = sc.nextInt();
            numbers.add(num);
        }
        numbers.sort(null);

        while(!numbers.isEmpty()) {
            System.out.print(numbers.removeLast() + " ");

            if(!numbers.isEmpty()) {
                System.out.print(numbers.removeFirst() + " ");
            }
        }

        sc.close();
    }
}
