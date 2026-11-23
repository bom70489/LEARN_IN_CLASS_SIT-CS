import java.util.Scanner;

public class FiniteStateMachine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // current_State
        char current_state1 = sc.next().charAt(0);
        char current_state2 = sc.next().charAt(0);

        // Clicking
        char clicking1 = sc.next().charAt(0);
        char clicking2 = sc.next().charAt(0);

        if(current_state1 == '0' && current_state2 == '0') {
            if(clicking1 == '-' && clicking2 == '1') {
                System.out.println("DnD");
            } else if(clicking1 == '1' && clicking2 == '-') {
                System.out.println("MuR");
            } else if(clicking1 == '-' && clicking2 == '-') {
                System.out.println("NEUTRAL");
            }
        } else if(current_state1 == '0' && current_state2 == '1') {
            if(clicking1 == '-' && clicking2 == '1') {
                System.out.println("NEUTRAL");
            } else if(clicking1 == '1' && clicking2 == '-') {
                System.out.println("MuR");
            } else if(clicking1 == '-' && clicking2 == '-') {
                System.out.println("DnD");
            }
        } else if(current_state1 == '1' && current_state2 == '0') {
            if(clicking1 == '-' && clicking2 == '1') {
                System.out.println("DnD");
            } else if(clicking1 == '1' && clicking2 == '-') {
                System.out.println("NEUTRAL");
            } else if(clicking1 == '-' && clicking2 == '-') {
                System.out.println("MuR");
            }
        }

        sc.close();
    }
}
