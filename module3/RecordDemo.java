import java.util.*;
import java.util.stream.*;

record Person(String name, int age) {}

public class RecordDemo {
    public static void main(String[] args) {

        List<Person> list = new ArrayList<>();

        list.add(new Person("Ravi", 20));
        list.add(new Person("Sita", 17));
        list.add(new Person("Arun", 25));

        // Print all
        System.out.println("All Persons:");
        list.forEach(System.out::println);

        // Filter age > 18
        System.out.println("\nAge > 18:");
        List<Person> adults = list.stream()
                                   .filter(p -> p.age() > 18)
                                   .collect(Collectors.toList());

        adults.forEach(System.out::println);
    }
}
