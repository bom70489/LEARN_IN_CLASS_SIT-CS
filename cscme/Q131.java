public class Q131 {
    public static void main(String[] args) {
        Factory fac1 = new Factory(67,9,10,1);
        System.out.println(fac1.getIron());
        System.out.println(fac1.getCopper());
        System.out.println(fac1.getSilver());

        System.out.println(fac1.getGold());
        System.out.println(fac1.getCircuitBoard());
        fac1.buildCircuitBoard(500000);
        fac1.buildCircuitBoard(850000);
        System.out.println(fac1.getIron());
      	System.out.println(fac1.getCopper());
        System.out.println(fac1.getSilver());
        System.out.println(fac1.getGold());
        System.out.println(fac1.getCircuitBoard());
    }
}

class Factory {
    private double iron;
    private double copper;
    private double silver;
    private double tons_gold;
    private int circuitBoard = 0;

    Factory(double iron , double copper , double silver , double tons_gold) {
        this.iron = iron;
        this.copper = copper;
        this.silver = silver;
        this.tons_gold = tons_gold;
        this.circuitBoard = 0;
    }

    public void buildCircuitBoard(int number) {
        double gramtoton = 1000000.0;

        this.silver -= (2.0 * number) / gramtoton;
        this.tons_gold -= (0.01 * number) / gramtoton;
        this.copper -= (5.0 * number) / gramtoton;

        circuitBoard += number;
    }

    public double getIron() {
        return iron;
    }

    public double getCopper() {
        return copper;
    }

    public double getGold() {
        return tons_gold;
    }

    public double getSilver() {
        return silver;
    }

    public int getCircuitBoard() {
        return circuitBoard;
    }

}