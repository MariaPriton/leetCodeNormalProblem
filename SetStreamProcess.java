import java.util.*;
import java.util.stream.Collectors;

public class SetStreamProcess {

    public static void main(String[] args) {
        setStreatWrapperClass();
        setStreatCustomClass();
    }
    public static void setStreatWrapperClass(){
        Set<Integer> numbers = Set.of(10, 15, 20, 25, 30);

        // Filter even numbers
        Set<Integer> evens = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toSet());

        // Map to squares
        Set<Integer> squares = numbers.stream()
                .map(n -> n * n)
                .collect(Collectors.toSet());

        // Sort (convert to List)
        List<Integer> sorted = numbers.stream()
                .sorted()
                .collect(Collectors.toList());

        // Sum
        int sum = numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();

        // Max
        Optional<Integer> max = numbers.stream()
                .max(Integer::compare);

        System.out.println("Evens: " + evens);
        System.out.println("Squares: " + squares);
        System.out.println("Sorted: " + sorted);
        System.out.println("Sum: " + sum);
        System.out.println("Max: " + max.orElse(null));
    }


    public static void setStreatCustomClass(){
        Set<Employee> employees = Set.of(
                new Employee("Alice", 30, 70000),
                new Employee("Bob", 25, 50000),
                new Employee("Charlie", 35, 90000),
                new Employee("Diana", 28, 60000)
        );

        // Filter employees with salary > 60000
        Set<Employee> highEarners = employees.stream()
                .filter(e -> e.salary > 60000)
                .collect(Collectors.toSet());

        // Map to names
        Set<String> names = employees.stream()
                .map(e -> e.name)
                .collect(Collectors.toSet());

        // Sort by age (convert to List)
        List<Employee> sortedByAge = employees.stream()
                .sorted(Comparator.comparingInt(e -> e.age))
                .collect(Collectors.toList());

        // Group by age
        Map<Integer, List<Employee>> groupedByAge = employees.stream()
                .collect(Collectors.groupingBy(e -> e.age));

        // Average salary
        double avgSalary = employees.stream()
                .mapToDouble(e -> e.salary)
                .average()
                .orElse(0);


        System.out.println("High Earners: " + highEarners);
        System.out.println("Names: " + names);
        System.out.println("Sorted by Age: " + sortedByAge);
        System.out.println("Grouped by Age: " + groupedByAge);
        System.out.println("Average Salary: " + avgSalary);
    }
}



/*
Operation	Wrapper Class (Set<Integer>)	Custom Class (Set<Employee>)
filter	n -> n % 2 == 0	e -> e.salary > 60000
map	n -> n * n	e -> e.name
sorted	Comparator.naturalOrder()	Comparator.comparingInt(e -> e.age)
collect	Collectors.toSet()	Same
groupingBy	N/A	Collectors.groupingBy(e -> e.age)
average	mapToInt().average()	mapToDouble(e -> e.salary).average()
sum	mapToInt().sum()	mapToDouble().sum()*/

