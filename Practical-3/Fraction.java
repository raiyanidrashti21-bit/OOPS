import java.util.Objects;

class Fraction {
    private int num;
    private int den;

    Fraction(int num, int den) {

        int g = gcd(num, den);

        this.num = num / g;
        this.den = den / g;
    }

    int gcd(int a, int b) {

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return Math.abs(a);
    }

    public String toString() {
        return num + "/" + den;
    }

    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (!(obj instanceof Fraction))
            return false;

        Fraction f = (Fraction) obj;

        return num == f.num && den == f.den;
    }

    public int hashCode() {
        return Objects.hash(num, den);
    }
}