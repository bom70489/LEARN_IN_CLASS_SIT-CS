import java.util.Scanner;

public class Q69 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String words = sc.nextLine();
        int leu = 0;
        int pro = 0;
        int his = 0;
        int gln = 0;
        int arg = 0;

        if(words.length() >= 3) {
            for(int i = 0; i < words.length(); i += 3) {
                String codon = words.substring(i , i + 3);
                
                switch(codon) {
                    case "CUU":
                    case "CUC":
                    case "CUA":
                    case "CUG":
                        leu++;
                        break;
                    case "CCU":
                    case "CCC":
                    case "CCA":
                    case "CCG":
                        pro++;
                        break;
                    case "CAU":
                    case "CAC":
                        his++;
                        break;
                    case "CAA":
                    case "CAG":
                        gln++;
                        break;
                    case "CGU":
                    case "CGC":
                    case "CGA":
                    case "CGG":
                        arg++;
                        break;
                }
            }
        }

        System.out.printf("%d %d %d %d %d" , leu , pro , his , gln , arg);

        sc.close();
    }
}
