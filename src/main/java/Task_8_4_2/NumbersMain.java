package Task_8_4_2;

 
import java.util.ArrayList;
 
public class NumbersMain {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(5);
        numbers.add(8);
        numbers.add(20);
        numbers.add(15);
        numbers.add(3);
        numbers.add(12);
        numbers.add(7);
        System.out.println("Original: " + numbers);

        int result = numbers.stream()
                .filter(n -> n % 2 != 0)
                .map(n -> n * 2)
                .reduce(0, (a, b) -> a + b);

        System.out.println("Result: " + result);
    }
}
 