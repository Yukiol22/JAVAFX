package Task_8_4_1;

import java.util.Arrays;

public class MeanMain {
    public static void main(String[] args) {
        double[] numbers = {4.5, 7.0, 3.5, 9.0, 6.0};


        double sum = Arrays.stream(numbers).reduce(0, (a, b) -> a + b);

        double mean = sum / numbers.length;

        System.out.println("Sum: " + sum);
        System.out.println("Mean: " + mean);
    }
}