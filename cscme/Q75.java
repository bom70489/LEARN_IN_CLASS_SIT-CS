import java.util.Scanner;

public class Q75 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String first_person = sc.next().toLowerCase();
        String second_person = sc.next().toLowerCase();

        if(first_person.equals("rock")) {
            if(second_person.equals("rock")) {
                System.out.println("Draw");
            } else if(second_person.equals("scissors")) {
                System.out.println("Mr.Ukrit Ruckcharti");
            } else if(second_person.equals("paper")) {
                System.out.println("Dr.Worarat Krathu");
            }
        } else if(first_person.equals("scissors")) {
            if(second_person.equals("rock")) {
                System.out.println("Dr.Worarat Krathu");
            } else if(second_person.equals("scissors")) {
                System.out.println("Draw");
            } else if(second_person.equals("paper")) {
                System.out.println("Mr.Ukrit Ruckcharti");
            }
        } else if(first_person.equals("paper")) {
            if(second_person.equals("rock")) {
                System.out.println("Mr.Ukrit Ruckcharti");
            } else if(second_person.equals("scissors")) {
                System.out.println("Dr.Worarat Krathu");
            } else if(second_person.equals("paper")) {
                System.out.println("Draw");
            }
        }

        sc.close();
    }
}
