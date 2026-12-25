// Title: Custom Comparator Chain for Sorting

// A comparator chain allows you to combine multiple sorting criteria in sequence.
// Use this when you need to sort objects by multiple fields with fallback priorities,
// applying each comparator until one returns a non-zero result.

import java.util.Arrays;
import java.util.Comparator;

record Employee(String name, String department, double salary) {}

class ComparatorChain<T> implements Comparator<T> {
    private final Comparator<T>[] comparators;
    
    @SafeVarargs
    ComparatorChain(Comparator<T>... comparators) {
        this.comparators = comparators;
    }
    
    @Override
    public int compare(T a, T b) {
        for (Comparator<T> comparator : comparators) {
            int result = comparator.compare(a, b);
            if (result != 0) {
                return result;
            }
        }
        return 0;
    }
}

public class CustomComparatorChainDemo {
    public static void main(String[] args) {
        Employee[] employees = {
            new Employee("Alice", "Engineering", 95000),
            new Employee("Bob", "Sales", 75000),
            new Employee("Charlie", "Engineering", 85000),
            new Employee("Diana", "Sales", 85000),
            new Employee("Eve", "Engineering", 85000)
        };
        
        System.out.println("Original order:");
        Arrays.stream(employees).forEach(System.out::println);
        
        ComparatorChain<Employee> chain = new ComparatorChain<>(
            Comparator.comparing(Employee::department),
            Comparator.comparing(Employee::salary).reversed(),
            Comparator.comparing(Employee::name)
        );
        
        Arrays.sort(employees, chain);
        
        System.out.println("\nSorted by department, then salary (descending), then name:");
        Arrays.stream(employees).forEach(System.out::println);
    }
}
