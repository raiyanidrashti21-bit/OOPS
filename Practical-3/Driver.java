class Driver {
    public static void main(String[] args) {

        Fraction f1 = new Fraction(1, 2);
        Fraction f2 = new Fraction(2, 4);
        Fraction f3 = new Fraction(3, 6);
        Fraction f4 = new Fraction(5, 10);
        Fraction f5 = new Fraction(3, 4);

        System.out.println("Fraction 1: " + f1);
        System.out.println("Fraction 2: " + f2);
        System.out.println("Fraction 3: " + f3);
        System.out.println("Fraction 4: " + f4);
        System.out.println("Fraction 5: " + f5);

        System.out.println("f1 equals f2: " + f1.equals(f2));
        System.out.println("f1 equals f3: " + f1.equals(f3));
        System.out.println("f1 equals f4: " + f1.equals(f4));
        System.out.println("f1 equals f5: " + f1.equals(f5));
    }
}