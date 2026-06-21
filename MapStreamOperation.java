import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MapStreamOperation {

    public static void main(String[] args) {

        Map<String, Integer> fruitMap = new HashMap<>();
        fruitMap.put("apple", 10);
        fruitMap.put("orange", 25);
        fruitMap.put("mango", 15);

        // Step 1: Convert to list of entries
        List<Map.Entry<String, Integer>> list = new ArrayList<>(fruitMap.entrySet());

        // Step 2: Sort by value (descending)

        list.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));
        list.stream().sorted(Comparator.comparingInt(Map.Entry::getValue));


        // Step 3: Put back into LinkedHashMap to preserve order
        Map<String, Integer> sortedMap = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> entry : list) {
            sortedMap.put(entry.getKey(), entry.getValue());
        }

        // Print result
        System.out.println(sortedMap);

//        Direct Result
        Map<String,Integer> directSort = fruitMap
                .entrySet()
                .stream()
                .sorted(
                        Comparator
                                .comparingInt(
                                        Map.Entry<String,Integer>::getValue
                                )
                                .reversed()
                )
                .collect(
                        LinkedHashMap::new,
                        (e,q)->e.put(q.getKey(),q.getValue()),
                        LinkedHashMap::putAll
                );
        System.out.println(directSort);


        Map<String, Integer> scores = Map.of(
                "Alice", 85,
                "Bob", 92,
                "Charlie", 78,
                "Diana", 90
        );
//        1. flatMap: Flatten nested structures
        List<String> scoreDescriptions = scores.entrySet().stream()
                .flatMap(entry -> Stream.of(entry.getKey() + " scored " + entry.getValue()))
                .collect(Collectors.toList());
        scores.values().stream().mapToInt(Integer::intValue).sum();
        scores.entrySet().stream().sorted(Comparator.comparingInt(Map.Entry::getValue)).toList();
        System.out.println(scoreDescriptions);


//        2. partitioningBy: Split into two groups
        Map<Boolean, List<Map.Entry<String, Integer>>> partitioned = scores.entrySet().stream()
                .collect(Collectors.partitioningBy(entry -> entry.getValue() >= 80));
        System.out.println(partitioned);



//        3. parallelStream: Parallel processing

        int totalScore = scores.values().parallelStream()
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println(totalScore);

        listWithWrapperClass();
        listWithCustomClass();
    }
    public static void listWithCustomClass(){
        Map<String, Employee> employeeMap = new HashMap<>();
        employeeMap.put("E1", new Employee("Alice", 30, 70000,"Private"));
        employeeMap.put("E2", new Employee("Bob", 25, 50000,"Public"));
        employeeMap.put("E3", new Employee("Charlie", 35, 90000,"Private"));
        employeeMap.put("E4", new Employee("Diana", 28, 60000,"Public"));


        LinkedHashMap li = employeeMap.entrySet().stream().filter(i->i.getValue().getAge()>25).collect(
                LinkedHashMap::new,
                (e,q)->e.put(q.getValue().getName(),q.getValue()),
                LinkedHashMap::putAll);
        System.out.println(li);


        System.out.println("Employee Name : "+employeeMap.entrySet().stream().map((Map.Entry<String,Employee> e)->e.getValue().getSalary()).toList());
        // Filter employees with salary > 60000
        Map<String, Employee> highEarners = employeeMap.entrySet().stream()
                .filter(entry -> entry.getValue().salary > 60000)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
        Map<String, Employee> highEarners1 = employeeMap.entrySet().stream()
                .filter(entry -> entry.getValue().salary > 60000)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        List<Map.Entry<String, Employee>> salarySortedEmployeeList = employeeMap.entrySet().stream().sorted(Comparator.comparingDouble((Map.Entry<String,Employee> e)->e.getValue().getSalary()).reversed()).toList();
        System.out.println("Salary Desc Sorted List : "+salarySortedEmployeeList);

        Map<String, Employee> salarySortedEmployeeWrongMap = employeeMap.entrySet().stream().sorted(Comparator.comparingDouble((Map.Entry<String,Employee> e)->e.getValue().getSalary()).reversed())
                .collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue));
        System.out.println("Salary Desc Sorted Wrong Map : "+salarySortedEmployeeWrongMap);

        Map<String, Employee> salarySortedEmployeeMap = employeeMap.entrySet().stream().sorted(Comparator.comparingDouble((Map.Entry<String,Employee> e)->e.getValue().getSalary()).reversed())
                .collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue,(e1, e2) -> e1, // merge function (not relevant here)
                        LinkedHashMap::new   // supplier to preserve order
                ));
        System.out.println("Salary Desc Sorted Map : "+salarySortedEmployeeMap);

        // Map to employee names
        List<String> employeeNames = employeeMap.values().stream()
                .map(emp -> emp.name)
                .collect(Collectors.toList());

        // Sort by age
        List<Map.Entry<String, Employee>> sortedByAge = employeeMap.entrySet().stream()
                .sorted(Comparator.comparing(entry -> entry.getValue().age))
                .collect(Collectors.toList());

        // Group by age
        Map<Integer, List<Employee>> groupedByAge = employeeMap.values().stream()
                .collect(Collectors.groupingBy(emp -> emp.age));

        // Average salary
        double avgSalary = employeeMap.values().stream()
                .mapToDouble(emp -> emp.salary)
                .average()
                .orElse(0);

        System.out.println("High Earners: " + highEarners);
        System.out.println("Employee Names: " + employeeNames);
        System.out.println("Sorted by Age: " + sortedByAge);
        System.out.println("Grouped by Age: " + groupedByAge);
        System.out.println("Average Salary: " + avgSalary);


        Map<String, List<Employee>> employeeMapList = new HashMap<>();
        employeeMapList.put("E1", List.of(new Employee("Alice", 30, 70000,"Private"),new Employee("Alice", 20, 70000,"Private")));
        employeeMapList.put("E2", List.of(new Employee("Bob", 25, 50000,"Public"),new Employee("Bob", 25, 50000,"Public")));
        employeeMapList.put("E3", List.of(new Employee("Charlie", 35, 90000,"Private")));
        employeeMapList.put("E4", List.of(new Employee("Diana", 28, 60000,"Public")));
        Map<String,List<Employee>> filteredEmployeeList =employeeMapList.entrySet()
                .stream().
                filter(entry -> !entry.getValue()
                        .stream()
                        .filter(age->age.getAge()>25).toList().isEmpty())
                .collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue));
        System.out.println("Satisfied Key And Value FilteredListMap : "+filteredEmployeeList);


        Map<String, List<Employee>> filteredSalistfyObjectAloneEmployeeList = employeeMapList.entrySet()
                .stream()
                .map(entry -> Map.entry(
                        entry.getKey(),
                        entry.getValue().stream()
                                .filter(emp -> emp.getAge() > 25) // keep only satisfying employees
                                .toList()
                ))
                .filter(entry -> !entry.getValue().isEmpty()) // remove empty lists
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        System.out.println("FilteredListMap SatisyConditionObject Alone: " + filteredSalistfyObjectAloneEmployeeList);
    }
    public static void listWithWrapperClass(){
        Map<String, Integer> scores = Map.of(
                "Alice", 85,
                "Bob", 92,
                "Charlie", 78,
                "Diana", 90
        );


        // Filter entries with score > 80
        Map<String, Integer> highScores = scores.entrySet().stream()
                .filter(entry -> entry.getValue() > 80)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        // Map to names only
        List<String> names = scores.keySet().stream()
                .collect(Collectors.toList());

        // Map to scores only
        List<Integer> values = scores.values().stream()
                .collect(Collectors.toList());

        // Sort by score
        List<Map.Entry<String, Integer>> sortedByScore = scores.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toList());

        // Sum of scores
        int totalScore = scores.values().stream()
                .mapToInt(Integer::intValue)
                .sum();

        System.out.println("High Scores: " + highScores);
        System.out.println("Names: " + names);
        System.out.println("Sorted by Score: " + sortedByScore);
        System.out.println("Total Score: " + totalScore);
    }
}




/*
Operation	Wrapper Class (Map<String, Integer>)	Custom Class (Map<String, Employee>)
filter	entry.getValue() > 80	entry.getValue().salary > 60000
map	entry.getKey() or entry.getValue()	emp -> emp.name
sorted	comparingByValue()	comparing(emp -> emp.age)
collect	Collectors.toMap(...)	Same
groupingBy	N/A (less common)	Collectors.groupingBy(emp -> emp.age)
average	mapToInt(Integer::intValue)	mapToDouble(emp -> emp.salary)
sum	mapToInt().sum()	mapToDouble().sum()*/


