// Title: Custom Comparator Chain for Multi-Level Sorting

// A flexible way to sort objects by multiple criteria in sequence.
// Use this when you need to sort by primary key, then secondary key, etc.,
// without manually writing complex nested if-statements in comparisons.

import java.util.*;

record Person(String name, int age, double salary) {}

class ComparatorChain<T> {
    private final List<Comparator<T>> comparators = new ArrayList<>();
    
    public ComparatorChain<T> thenBy(Comparator<T> comparator) {
        comparators.add(comparator);
        return this;
    }
    
    public Comparator<T> build() {
        return (a, b) -> {
            for (Comparator<T> comp : comparators) {
                int result = comp.compare(a, b);
                if (result != 0) {
                    return result;
                }
            }
            return 0;
        };
    }
}

public class CustomComparatorChain {
    public static void main(String[] args) {
        List<Person> people = Arrays.asList(
            new Person("Alice", 30, 75000),
            new Person("Bob", 25, 60000),
            new Person("Alice", 25, 80000),
            new Person("Charlie", 30, 55000)
        );
        
        System.out.println("Original order:");
        people.forEach(System.out::println);
        
        Comparator<Person> chain = new ComparatorChain<Person>()
            .thenBy(Comparator.comparing(Person::name))
            .thenBy(Comparator.comparing(Person::age))
            .thenBy(Comparator.comparing(Person::salary).reversed())
            .build();
        
        people.sort(chain);
        
        System.out.println("\nSorted by name, then age, then salary (descending):");
        people.forEach(System.out::println);
    }
}
