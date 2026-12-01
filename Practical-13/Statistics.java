public class Statistics {

    static <N extends Number> double average(N[] values) {

        double sum = 0;

        for (N value : values) {
            sum += value.doubleValue();
        }

        return sum / values.length;
    }

    public static void main(String[] args) {

        Integer[] numbers = {10, 20, 30, 40};

        Double[] decimals = {10.5, 20.5, 30.5};

        System.out.println("Integer Average: "
                + average(numbers));

        System.out.println("Double Average: "
                + average(decimals));
    }
}