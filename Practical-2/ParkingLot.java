
class ParkingLot {
    private int twoWheelers = 0;
    private int fourWheelers = 0;

    private final int twoCap;
    private final int fourCap;

    private static long revenue = 0;

    ParkingLot(int twoCap, int fourCap) {
        this.twoCap = twoCap;
        this.fourCap = fourCap;
    }

    void park(String type) {
        if (type.equalsIgnoreCase("two")) {
            if (twoWheelers < twoCap) {
                twoWheelers++;
                revenue += 20;
                System.out.println("Two wheeler parked");
            } else {
                System.out.println("Full");
            }
        }
        else if (type.equalsIgnoreCase("four")) {
            if (fourWheelers < fourCap) {
                fourWheelers++;
                revenue += 40;
                System.out.println("Four wheeler parked");
            } else {
                System.out.println("Full");
            }
        }
    }

    void leave(String type) {
        if (type.equalsIgnoreCase("two") && twoWheelers > 0)
            twoWheelers--;

        else if (type.equalsIgnoreCase("four") && fourWheelers > 0)
            fourWheelers--;
    }

    public static void main(String[] args) {
        ParkingLot p = new ParkingLot(2, 1);

        p.park("two");
        p.park("two");
        p.park("two");
        p.park("four");

        p.leave("two");

        System.out.println("Two wheelers: " + p.twoWheelers);
        System.out.println("Four wheelers: " + p.fourWheelers);
        System.out.println("Revenue: " + revenue);
    }
}