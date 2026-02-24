import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ListStreamOperation {
    public static void main(String[] args) {
        listWithWrapper();
        listWithCustomClass();
    }






    public static void listWithWrapper(){
        List<Integer> numbers = Arrays.asList(5, 2, 9, 1, 7,7,9);

        String joinedData = IntStream.range(0,numbers.size()-1).mapToObj(i->numbers.get(i).toString()).collect(Collectors.joining(" "));
        IntStream.range(0,numbers.size()).max();
        numbers.stream().mapToInt(i->i).sum();
        numbers.stream().sorted(Comparator.comparingInt(Integer::intValue).reversed()).collect(Collectors.toList());
        numbers.stream().filter(integer -> integer.equals(7)).collect(Collectors.toList());
        numbers.stream().distinct();
        numbers.getFirst();
        System.out.println(numbers.getFirst().toString());

        // Filter even numbersCollectors.joining()
        List<Integer> evens = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());

        // Map to square
        List<Integer> squares = numbers.stream()
                .map(n -> n * n)
                .collect(Collectors.toList());

        // Sort ASC
        List<Integer> sorted = numbers.stream()
                .sorted()
                .collect(Collectors.toList());
        numbers.sort(Comparator.comparingInt((Integer::intValue)));

        // Sort DESC
        List<Integer> sortedDesc = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());

        // Reduce (sum)
        int sum = numbers.stream()
                .reduce(0, Integer::sum);
        int sum1 = numbers.stream().mapToInt(Integer::intValue).sum();


        // Average (sum)
        Double average = numbers.stream().mapToInt(Integer::intValue).average().getAsDouble();


        // Count
        long count = numbers.stream()
                .count();
        Integer count1 = numbers.size();

//        Distinct Integer
        List<Integer> common = numbers.stream().distinct().toList();

        // Find max
        Optional<Integer> max = numbers.stream()
                .max(Integer::compare);
        int max1 = numbers.stream().max(Comparator.comparingInt(Integer::intValue)).orElse(0);
        int max2 = numbers.stream().max(Comparator.comparingInt(Integer::intValue)).orElseThrow();
        int max3 = numbers.stream()
                .reduce(0, Integer::max);

//        Find Min
        Optional<Integer> min = numbers.stream().min(Integer::compare);
        int min1 = numbers.stream().max(Comparator.comparingInt(Integer::intValue)).orElse(0);
        int min2 = numbers.stream().min(Comparator.comparingInt(Integer::intValue)).orElseThrow();
        int min3 = numbers.stream()
                .reduce(0, Integer::min);

        // Print results
        System.out.println("Evens: " + evens);
        System.out.println("Squares: " + squares);
        System.out.println("Sorted ASC: " + sorted);
        System.out.println("Sorted DESC: " + sortedDesc);
        System.out.println("Sum: " + sum);
        System.out.println("Count: " + count);
        System.out.println("Max: " + max.orElse(null));
        System.out.println("Distinct :"+common);
        System.out.println("Average :"+average);
    }


    public static void listWithCustomClass(){
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", 30, 70000,"Public"),
                new Employee("Bob", 25, 50000,"Private"),
                new Employee("Charlie", 35, 90000,"Public"),
                new Employee("Diana", 28, 60000,"Private")
        );

        // Filter employees older than 28
        List<Employee> filtered = employees.stream()
                .filter(e -> e.age > 28)
                .collect(Collectors.toList());



        // Map to names
        List<String> names = employees.stream()
                .map(e -> e.name)
                .collect(Collectors.toList());

        // Sort by salary ASC
        List<Employee> sortedBySalaryASC = employees.stream()
                .sorted(Comparator.comparingDouble(e -> e.salary))
                .collect(Collectors.toList());

        // Sort by salary DESC
        List<Employee> sortedBySalaryDESC = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .collect(Collectors.toList());

        List<Employee> sortAge = employees.stream()
                .sorted(Comparator.comparingInt(Employee::getAge))
                .collect(Collectors.toList());



        // Group by EmployeeType Sum Salery
        Map<String, Double> salaryByType = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getEmployeeType,
                        Collectors.summingDouble(Employee::getSalary)
                ));


        // Group by age
        Map<Integer, List<Employee>> groupedByAge = employees.stream()
                .collect(Collectors.groupingBy(e -> e.age));

        // Average salary
        double avgSalary = employees.stream()
                .mapToDouble(e -> e.salary)
                .average()
                .orElse(0);

        // Sum salary
        double sumSalery = employees.stream()
                .mapToDouble(e -> e.salary)
                .sum();


        // Print results
        System.out.println("Filtered: " + filtered);
        System.out.println("Names: " + names);
        System.out.println("Sorted by Salary: " + sortedBySalaryASC);
        System.out.println("Grouped by Age: " + groupedByAge);
        System.out.println("Average Salary: " + avgSalary);
        System.out.println("Group SaleryType Sum :"+salaryByType);
    }
}

class Employee {
    String name;

    public String getEmployeeType() {
        return employeeType;
    }

    public void setEmployeeType(String employeeType) {
        this.employeeType = employeeType;
    }

    String employeeType;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    int age;
    double salary;

    Employee(String name, int age, double salary,String employeeType) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.employeeType=employeeType;
    }

    Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    Employee(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public String toString() {
        return name + " (" + age + ") - $" + salary;
    }
}



/*
Operation	Wrapper Class Example	Custom Class Example
filter	n -> n % 2 == 0	e -> e.age > 30
map	n -> n * n	e -> e.name
sorted	Comparator.naturalOrder()	Comparator.comparing(e -> e.salary)
reduce	Integer::sum	Double::sum on salary
collect	Collectors.toList()	Collectors.groupingBy(e -> e.age)
count	stream().count()	Same
max/min	Comparator.naturalOrder()	Comparator.comparing(e -> e.salary)
average	mapToInt().average()	mapToDouble(e -> e.salary).average()*/

