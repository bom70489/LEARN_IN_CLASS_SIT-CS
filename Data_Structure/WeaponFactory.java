import java.util.Scanner;

public class WeaponFactory {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ingot = sc.nextInt();

        int sword = 0;
        int shield = 0;
        int helmet = 0;
        int remain = ingot;

        if(remain >= 21) {
            remain -= 21;
            sword++;
            shield++;
            helmet++;
        }

        while(remain >= 3) {
            if(remain >= 10) {
                remain -= 10;
                sword++;
            }
            if(remain >= 8) {
                remain -= 8;
                shield++;
            }
            if(remain >= 3) {
                remain -= 3;
                helmet++;
            }
        }

        System.out.printf("%d %d %d %d" , sword , shield , helmet , remain);
        
        sc.close();
    }
}
