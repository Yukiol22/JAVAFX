package Task_8_3;

import java.util.ArrayList;
import java.util.Comparator;

public class PersonMain {
    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();
        people.add(new Person("Aplha", 30, "Oslo"));
        people.add(new Person("Bravo", 25, "London"));
        people.add(new Person("Charlie", 35, "Oslo"));
        people.add(new Person("Echo", 22, "Stocholm"));
        people.add(new Person("Eddie", 20, "Helsinki"));
        people.add(new Person("Fox", 28, "London"));

        System.out.println("Original:");
        people.forEach(p -> System.out.println("  " + p));

        people.sort((a, b) -> a.getAge() - b.getAge());
        System.out.println("Sorted by age:");
        people.forEach(p -> System.out.println("  " + p));


        people.removeIf(p -> !p.getCity().equals("London"));
        System.out.println("Only London:");
        people.forEach(p -> System.out.println("  " + p));


    }
}