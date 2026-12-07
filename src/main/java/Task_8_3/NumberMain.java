package Task_8_3;

import java.util.ArrayList;

public class NumberMain {
    private static int sum = 0;

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(5);
        numbers.add(8);
        numbers.add(20);
        numbers.add(15);
        numbers.add(3);
        numbers.add(12);
        System.out.println("Original: " + numbers);


        numbers.removeIf(n -> n % 2 == 0);
        System.out.println("Without even numbers: " + numbers);

        numbers.replaceAll(n -> n * 2);
        System.out.println("Doubled: " + numbers);

        numbers.forEach(n -> sum = sum + n);
        System.out.println("Sum: " + sum);
    }
}