import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class ListStreamOperation {


    public static void main(String[] args) {
        listWithWrapper();
        listWithCustomClass();
        listWithKenBureauLoan();
    }

    private static Boolean checkContainsGoldOrKcc(String accountType){
        return accountType.toLowerCase().contains("gold") || accountType.toLowerCase().contains("kisan") ? Boolean.TRUE:Boolean.FALSE;
    }

    public static void listWithKenBureauLoan(){
        List<KenBureauLoans> kenBureauLoansList = Arrays.asList(
                new KenBureauLoans(1,"Individual","ACC001",50000L,2000L,100000L,new Date(2025,10,10),new Date(),5000L,4800,15L,"Overdue","Active","ABC Bank","Personal Loan","Monthly",24,12.5,"YYYYNNYY",LocalDateTime.now(),0,0,null,"Unsecured",5000L,101,0L,"None"),
                new KenBureauLoans(2,"Joint","ACC002",0L,0L,50000L,new Date(2025,11,10),new Date(),2500L,2500,0L,"Closed","Closed","XYZ Bank","Home Loan","Monthly",20,8.5,"YYYYYYYY",LocalDateTime.now(),0,50000,"2026-05-01","Secured",2500L,102,0L,"None"),
                new KenBureauLoans(3,"Individual","ACC003",75000L,5000L,120000L,new Date(2025,12,10),new Date(),6000L,6000,30L,"Overdue","Active","LMN Bank","Car Loan","Monthly",36,10.0,"YYNNYYNN",LocalDateTime.now(),0,0,null,"Secured",6000L,103,0L,"None"),
                new KenBureauLoans(4,"Individual","ACC004",0L,0L,80000L,new Date(2025,10,10),new Date(),4000L,4000,0L,"Settled","Settled","PQR Bank","Personal Loan","Monthly",24,11.0,"YYYYYYYY",LocalDateTime.now(),0,80000,"2026-04-15","Unsecured",4000L,104,0L,"None"),
                new KenBureauLoans(5,"Individual","ACC005",30000L,10000L,90000L,new Date(2025,11,10),new Date(),4500L,4500,60L,"Default","Active","DEF Bank","Business Loan","Quarterly",12,14.0,"NNNNNNNN",LocalDateTime.now(),20000,0,null,"Secured",4500L,105,0L,"None"),
                new KenBureauLoans(6,"Joint","ACC006",60000L,0L,60000L,new Date(),new Date(2025,12,10),5000L,5000,0L,"Active","Active","UVW Bank","Education Loan","Monthly",12,7.5,"YYYYYYYY",LocalDateTime.now(),0,0,null,"Unsecured",5000L,106,0L,"None"),
                new KenBureauLoans(7,"Individual","ACC007",40000L,2000L,70000L,new Date(2025,10,10),new Date(),3500L,3500,10L,"Overdue","Active","JKL Bank","Personal Loan","Monthly",18,9.0,"YYYNYYYN",LocalDateTime.now(),0,0,null,"Unsecured",3500L,107,0L,"None"),
                new KenBureauLoans(8,"Individual","ACC008",0L,0L,120000L,new Date(2025,11,10),new Date(),5000L,5000,0L,"WrittenOff","Closed","MNO Bank","Home Loan","Monthly",24,8.0,"NNNNNNNN",LocalDateTime.now(),100000,0,"2026-03-10","Secured",5000L,108,0L,"None"),
                new KenBureauLoans(9,"Individual","ACC009",20000L,5000L,60000L,new Date(2025,12,10),new Date(),3000L,3000,20L,"Dispute","Active","RST Bank","Car Loan","Monthly",20,9.5,"YYNNYYNN",LocalDateTime.now(),0,0,null,"Secured",3000L,109,5000L,"Pending"),
                new KenBureauLoans(10,"Joint","ACC010",100000L,0L,180000L,new Date(2025,10,10),new Date(),8000L,8000,0L,"Active","Active","QWE Bank","Business Loan","Monthly",12,12.0,"YYYYYYYY",LocalDateTime.now(),0,0,null,"Secured",8000L,110,0L,"None")
        );

        List<Map<String,String>> result = kenBureauLoansList.stream().filter(i -> i.getInstallmentAmount() > 1000)
                .map(i ->{
                    Map<String,String> map = new HashMap<>();
                    map.put("ownershipType",i.getOwnerShipType().toUpperCase());
                    map.put("frequency",i.getFrequency().toLowerCase());
                    return map;
                }
        ).collect(Collectors.toList());
        System.out.println("Expected Out"+result);


        Map<String,String> result2 = kenBureauLoansList.stream().filter(i -> i.getInstallmentAmount() > 1000)
                .map(i ->{
                            Map<String,String> map = new HashMap<>();
                            map.put("ownershipType",i.getOwnerShipType().toUpperCase());
                            map.put("frequency",i.getFrequency().toLowerCase());
                          return map;
                        }
                ).findFirst().orElse(null);
        System.out.println("Expected OutMap"+result);

        // Assuming KenBureauLoans has a getEmiAmount() method returning BigDecimal or Double
        Map<String,List<KenBureauLoans>> emiSumsByGroup = kenBureauLoansList.stream()
                .filter(i -> checkContainsGoldOrKcc(i.getAccounttype()).equals(Boolean.FALSE))
                .filter(i -> !i.getAccountStatus().equalsIgnoreCase("CLOSED"))
                .collect(
                        Collectors.groupingBy(i->i.getDateSanctioned()+"_"+i.getSanctionAmount()+"_"+i.getInstallmentAmount(),Collectors.toList())// or getInstallmentAmount
                );


        System.out.println(emiSumsByGroup);

        // Assuming KenBureauLoans has a getEmiAmount() method returning BigDecimal or Double
        Integer installmentSum = kenBureauLoansList.parallelStream()
                .filter(i -> checkContainsGoldOrKcc(i.getAccounttype()).equals(Boolean.FALSE))
                .filter(i -> !i.getAccountStatus().equalsIgnoreCase("CLOSED"))
                .collect(
                        Collectors.groupingBy(
                                i->i.getDateSanctioned()+"_"+i.getSanctionAmount()+"_"+i.getInstallmentAmount(),Collectors.toList())// or getInstallmentAmount
                ).entrySet()
                .stream()
                .filter(j->j.getValue().size()>1)
                .flatMap(
                        k->k.getValue()
                                .stream().map(l-> Math.toIntExact(l.getInstallmentAmount()))
                                .distinct())
                .mapToInt(Integer::intValue).sum();

        System.out.println("Common Sum of The Installment Amount :"+ installmentSum);
        kenBureauLoansList.sort(Comparator.comparingInt(i-> Math.toIntExact(i.getInstallmentAmount())));
        List<KenBureauLoans> sortedKenBureauBySanctionAmount = kenBureauLoansList
                .stream()
                .sorted(Comparator
                        .comparingInt(
                                i-> Math.toIntExact(i.getInstallmentAmount())
                        )
                )
                .limit(5)
                .toList();
        sortedKenBureauBySanctionAmount.forEach(i->System.out.println(i.getSanctionAmount()));


//1. Group by Bank → Status → Count of Loans
        Map<String, Map<String, Long>> loansByBankStatus = kenBureauLoansList.stream()
                .collect(Collectors.groupingBy(
                        KenBureauLoans::getInstitutionName,
                        Collectors.groupingBy(
                                KenBureauLoans::getAccountStatus,
                                Collectors.counting()
                        )
                ));

        loansByBankStatus.forEach((bank, statusMap) -> {
            System.out.println("Bank: " + bank);
            statusMap.forEach((status, count) ->
                    System.out.println("   Status: " + status + " | Count: " + count));
        });



//        🔹 2. Average Interest Rate by Loan Type

        Map<String, Double> avgInterestByLoanType = kenBureauLoansList.stream()
                .collect(Collectors.groupingBy(
                        KenBureauLoans::getLoanType,
                        Collectors.averagingDouble(KenBureauLoans::getInterestRate)
                ));

        avgInterestByLoanType.forEach((loanType, avgRate) ->
                System.out.println("LoanType: " + loanType + " | Avg Interest: " + avgRate));

//🔹 3. Highest Sanction Amount per Ownership Type

        Map<String, Optional<KenBureauLoans>> maxSanctionByOwnership = kenBureauLoansList.stream()
                .collect(Collectors.groupingBy(
                        KenBureauLoans::getOwnerShipType,
                        Collectors.maxBy(Comparator.comparingLong(KenBureauLoans::getSanctionAmount))
                ));

        maxSanctionByOwnership.forEach((ownership, loan) ->
                System.out.println("Ownership: " + ownership + " | Max Sanction: " + loan.get().getSanctionAmount()));

//🔹 4. EMI Distribution by Security Type
        Map<String, IntSummaryStatistics> emiStatsBySecurity = kenBureauLoansList.stream()
                .collect(Collectors.groupingBy(
                        KenBureauLoans::getAccounttype,
                        Collectors.summarizingInt(l -> Math.toIntExact(l.getInstallmentAmount()))
                ));

        emiStatsBySecurity.forEach((security, stats) ->
                System.out.println("Security: " + security +
                        " | Min EMI: " + stats.getMin() +
                        " | Max EMI: " + stats.getMax() +
                        " | Avg EMI: " + stats.getAverage()));

//🔹 5. Loans with Overdue + Group by Month of Sanction

        Map<Integer, List<KenBureauLoans>> overdueByMonth = kenBureauLoansList.stream()
                .filter(l -> l.getLoanRepaymentStatus().equalsIgnoreCase("Overdue"))
                .collect(Collectors.groupingBy(
                        l -> l.getDateSanctioned().getMonth(), // legacy Date → month
                        Collectors.toList()
                ));

        overdueByMonth.forEach((month, loans) -> {
            System.out.println("Month: " + month);
            loans.forEach(l -> System.out.println("   -> " + l.getAccountNumber()));
        });

//🔹 6. Top-N EMI Loans per Bank

        Map<String, List<KenBureauLoans>> topEmiByBank = kenBureauLoansList.stream()
                .collect(Collectors.groupingBy(
                        KenBureauLoans::getInstitutionName,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream()
                                        .sorted(Comparator.comparingLong(KenBureauLoans::getInstallmentAmount).reversed())
                                        .limit(3) // top 3 per bank
                                        .toList()
                        )
                ));

        topEmiByBank.forEach((bank, loans) -> {
            System.out.println("Bank: " + bank);
            loans.forEach(l -> System.out.println("   -> EMI: " + l.getInstallmentAmount()));
        });



//        🔹 1. Earliest and Latest Sanction Date per Bank
        Map<String, Optional<Date>> earliestSanctionByBank = kenBureauLoansList.stream()
                .collect(Collectors.groupingBy(
                        KenBureauLoans::getInstitutionName,
                        Collectors.mapping(KenBureauLoans::getDateSanctioned,
                                Collectors.minBy(Date::compareTo))
                ));

        Map<String, Optional<Date>> latestSanctionByBank = kenBureauLoansList.stream()
                .collect(Collectors.groupingBy(
                        KenBureauLoans::getInstitutionName,
                        Collectors.mapping(KenBureauLoans::getDateSanctioned,
                                Collectors.maxBy(Date::compareTo))
                ));

//🔹 2. Average Loan Tenure by Sanction Year

        Map<Integer, Double> avgTenureByYear = kenBureauLoansList.stream()
                .collect(Collectors.groupingBy(
                        l -> l.getDateSanctioned().getYear(), // legacy Date → year
                        Collectors.averagingInt(KenBureauLoans::getNoOfInstallments)
                ));

//🔹 3. Count of Loans Sanctioned per Quarter

        Map<String, Long> loansByQuarter = kenBureauLoansList.stream()
                .collect(Collectors.groupingBy(
                        l -> {
                            int month = l.getDateSanctioned().getMonth();
                            int quarter = (month / 3) + 1;
                            return l.getDateSanctioned().getYear() + " Q" + quarter;
                        },
                        Collectors.counting()
                ));

//🔹 4. Overdue Loans Sorted by Sanction Date

        List<KenBureauLoans> overdueSortedByDate = kenBureauLoansList.stream()
                .filter(l -> l.getLoanRepaymentStatus().equalsIgnoreCase("Overdue"))
                .sorted(Comparator.comparing(KenBureauLoans::getDateSanctioned))
                .toList();

//🔹 5. Average EMI by Sanction Month

        Map<Integer, Double> avgEmiByMonth = kenBureauLoansList.stream()
                .collect(Collectors.groupingBy(
                        l -> l.getDateSanctioned().getMonth(),
                        Collectors.averagingLong(KenBureauLoans::getInstallmentAmount)
                ));

//🔹 6. Loan Age (in Days) Distribution

        Map<String, Long> loanAgeByAccount = kenBureauLoansList.stream()
                .collect(Collectors.toMap(
                        KenBureauLoans::getAccountNumber,
                        l -> ChronoUnit.DAYS.between(
                                l.getDateSanctioned().toInstant().atZone(ZoneId.systemDefault()).toLocalDate(),
                                LocalDate.now()
                        )
                ));


//        New List of the json object

        List<Map<String,Object>> result1 = kenBureauLoansList.stream()
                .map(i->{
                    Map<String,Object> in = new HashMap<>();
                    in.put("SanctionDate",i.getDateSanctioned());
                    in.put("disbursedAmount",i.getSanctionAmount());
                    in.put("emiAmount",getEmiAmount(i));
                    return in;
                })
                .toList();







    }
    public static Integer getEmiAmount(KenBureauLoans i){
        return 0;
    }





    public static void listWithWrapper(){


/*        1. Creation Methods
        of() → Create a stream from given integers.*/

        IntStream.of(1, 2, 3, 4).forEach(System.out::println);


        IntStream.range(1, 5).forEach(System.out::println); // 1,2,3,4


        IntStream.rangeClosed(1, 5).forEach(System.out::println); // 1,2,3,4,5


        IntStream.iterate(1, n -> n * 2).limit(5).forEach(System.out::println); // 1,2,4,8,16


        IntStream.generate(() -> (int)(Math.random() * 10)).limit(5).forEach(System.out::println);

        IntStream.range(1, 10).filter(n -> n % 2 == 0).forEach(System.out::println); // even numbers


        IntStream.range(1, 5).map(n -> n * n).forEach(System.out::println); // squares

        IntStream.of(1, 2).flatMap(n -> IntStream.range(0, n)).forEach(System.out::println); // 0, 0,1

        IntStream.of(1,2,2,3,3).distinct().forEach(System.out::println); // 1,2,3

        IntStream.of(5,3,1,4).sorted().forEach(System.out::println); // 1,3,4,5

        int total = IntStream.rangeClosed(1, 5).sum(); // 15

        OptionalDouble avg = IntStream.rangeClosed(1, 5).average(); // 3.0

        long count = IntStream.range(1, 10).count(); // 9

        OptionalInt min = IntStream.of(5,2,8).min(); // 2

        int product = IntStream.rangeClosed(1, 4).reduce(1, (a, b) -> a * b); // 24

        List<Integer> list = IntStream.range(1, 5).boxed().collect(Collectors.toList());

        boolean allEven = IntStream.of(2,4,6).allMatch(n -> n % 2 == 0); // true

        OptionalInt first = IntStream.range(1, 10).findFirst(); // 1

        Stream<Integer> boxed = IntStream.range(1, 5).boxed();



        DoubleStream ds = IntStream.of(1,2,3).asDoubleStream();
        List<Integer> numbers = Arrays.asList(5, 2, 9, 1, 7,7,9);

        Collections.sort(numbers,Comparator.comparingInt(Integer::intValue));
        String joinedData = IntStream.range(0,numbers.size()-1).mapToObj(i->numbers.get(i).toString()).collect(Collectors.joining(" "));
        IntStream.range(0,numbers.size()).max();
        numbers.stream().mapToInt(i->i).sum();
        numbers.stream().mapToInt(Integer::intValue).sum();
        numbers.stream().sorted(Comparator.comparingInt(Integer::intValue).reversed()).collect(Collectors.toList());
        numbers.stream().filter(integer -> integer.equals(7)).collect(Collectors.toList());
        numbers.stream().distinct();
        numbers.getFirst();
        System.out.println(numbers.getFirst().toString());



        // Using reduce to sum all numbers
        int sumValue = numbers.stream()
                .reduce(0, (a, b) -> a + b);

        System.out.println("Sum: " + sumValue);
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
                .sorted(Comparator.comparing(Integer::intValue))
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
        long count2 = numbers.stream()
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
        Optional<Integer> min4 = numbers.stream().min(Integer::compare);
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

        Boolean filtered1 = employees.stream()
                .filter(e -> e.age > 28)
                .collect(Collectors.toList()).stream().anyMatch(n->n.getSalary()>300000);

        System.out.println(filtered1);
        System.out.println(employees.stream().collect(Collectors.groupingBy(Employee::getEmployeeType,Collectors.summingDouble(Employee::getSalary))));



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

class KenBureauLoans {

    private Integer id;
    private String ownerShipType;
    private String accountNumber;
    private Long currentBalance;
    private Long pastDueAmount;
    private Long sanctionAmount;
    private Date dateSanctioned;
    private Date lastPaymentDate;
    private Long installmentAmount;
    private Integer surrogateInstallmentAmount;
    private Long daysPastDue;
    private String loanRepaymentStatus;
    private String accountStatus;
    private String institutionName;
    private String accounttype;
    private String frequency;
    private Integer noOfInstallments;
    private Double interestRate;
    private String paymentHistory;
    private LocalDateTime createdAt;
    private Integer writeOffAmount;
    private Integer settledAmount;
    private String closeddt;
    private String loanType;
    private Long actualInstallmentAmount;
    private Integer documentId;
    private Long disputeAmount;
    private String disputeStatus;

    // Constructor
    public KenBureauLoans(Integer id, String ownerShipType, String accountNumber,
                          Long currentBalance, Long pastDueAmount, Long sanctionAmount,
                          Date dateSanctioned, Date lastPaymentDate, Long installmentAmount,
                          Integer surrogateInstallmentAmount, Long daysPastDue,
                          String loanRepaymentStatus, String accountStatus, String institutionName,
                          String accountType, String frequency, Integer noOfInstallments,
                          Double interestRate, String paymentHistory, LocalDateTime createdAt,
                          Integer writeOffAmount, Integer settledAmount, String closeddt,
                          String loanType, Long actualInstallmentAmount, Integer documentId,
                          Long disputeAmount, String disputeStatus) {
        this.id = id;
        this.ownerShipType = ownerShipType;
        this.accountNumber = accountNumber;
        this.currentBalance = currentBalance;
        this.pastDueAmount = pastDueAmount;
        this.sanctionAmount = sanctionAmount;
        this.dateSanctioned = dateSanctioned;
        this.lastPaymentDate = lastPaymentDate;
        this.installmentAmount = installmentAmount;
        this.surrogateInstallmentAmount = surrogateInstallmentAmount;
        this.daysPastDue = daysPastDue;
        this.loanRepaymentStatus = loanRepaymentStatus;
        this.accountStatus = accountStatus;
        this.institutionName = institutionName;
        this.accounttype = accountType;
        this.frequency = frequency;
        this.noOfInstallments = noOfInstallments;
        this.interestRate = interestRate;
        this.paymentHistory = paymentHistory;
        this.createdAt = createdAt;
        this.writeOffAmount = writeOffAmount;
        this.settledAmount = settledAmount;
        this.closeddt = closeddt;
        this.loanType = loanType;
        this.actualInstallmentAmount = actualInstallmentAmount;
        this.documentId = documentId;
        this.disputeAmount = disputeAmount;
        this.disputeStatus = disputeStatus;
    }

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getOwnerShipType() { return ownerShipType; }
    public void setOwnerShipType(String ownerShipType) { this.ownerShipType = ownerShipType; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public Long getCurrentBalance() { return currentBalance; }
    public void setCurrentBalance(Long currentBalance) { this.currentBalance = currentBalance; }

    public Long getPastDueAmount() { return pastDueAmount; }
    public void setPastDueAmount(Long pastDueAmount) { this.pastDueAmount = pastDueAmount; }

    public Long getSanctionAmount() { return sanctionAmount; }
    public void setSanctionAmount(Long sanctionAmount) { this.sanctionAmount = sanctionAmount; }

    public Date getDateSanctioned() { return dateSanctioned; }
    public void setDateSanctioned(Date dateSanctioned) { this.dateSanctioned = dateSanctioned; }

    public Date getLastPaymentDate() { return lastPaymentDate; }
    public void setLastPaymentDate(Date lastPaymentDate) { this.lastPaymentDate = lastPaymentDate; }

    public Long getInstallmentAmount() { return installmentAmount; }
    public void setInstallmentAmount(Long installmentAmount) { this.installmentAmount = installmentAmount; }

    public Integer getSurrogateInstallmentAmount() { return surrogateInstallmentAmount; }
    public void setSurrogateInstallmentAmount(Integer surrogateInstallmentAmount) { this.surrogateInstallmentAmount = surrogateInstallmentAmount; }

    public Long getDaysPastDue() { return daysPastDue; }
    public void setDaysPastDue(Long daysPastDue) { this.daysPastDue = daysPastDue; }

    public String getLoanRepaymentStatus() { return loanRepaymentStatus; }
    public void setLoanRepaymentStatus(String loanRepaymentStatus) { this.loanRepaymentStatus = loanRepaymentStatus; }

    public String getAccountStatus() { return accountStatus; }
    public void setAccountStatus(String accountStatus) { this.accountStatus = accountStatus; }

    public String getInstitutionName() { return institutionName; }
    public void setInstitutionName(String institutionName) { this.institutionName = institutionName; }

    public String getAccounttype() { return accounttype; }
    public void setAccounttype(String accounttype) { this.accounttype = accounttype; }

    public String getFrequency() { return frequency; }
    public void setFrequency(String frequency) { this.frequency = frequency; }

    public Integer getNoOfInstallments() { return noOfInstallments; }
    public void setNoOfInstallments(Integer noOfInstallments) { this.noOfInstallments = noOfInstallments; }

    public Double getInterestRate() { return interestRate; }
    public void setInterestRate(Double interestRate) { this.interestRate = interestRate; }

    public String getPaymentHistory() { return paymentHistory; }
    public void setPaymentHistory(String paymentHistory) { this.paymentHistory = paymentHistory; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public Integer getWriteOffAmount() { return writeOffAmount; }
    public void setWriteOffAmount(Integer writeOffAmount) { this.writeOffAmount = writeOffAmount; }

    public Integer getSettledAmount() { return settledAmount; }
    public void setSettledAmount(Integer settledAmount) { this.settledAmount = settledAmount; }

    public String getCloseddt() { return closeddt; }
    public void setCloseddt(String closeddt) { this.closeddt = closeddt; }

    public String getLoanType() { return loanType; }
    public void setLoanType(String loanType) { this.loanType = loanType; }

    public Long getActualInstallmentAmount() { return actualInstallmentAmount; }
    public void setActualInstallmentAmount(Long actualInstallmentAmount) { this.actualInstallmentAmount = actualInstallmentAmount; }

    public Integer getDocumentId() { return documentId; }
    public void setDocumentId(Integer documentId) { this.documentId = documentId; }

    public Long getDisputeAmount() { return disputeAmount; }
    public void setDisputeAmount(Long disputeAmount) { this.disputeAmount = disputeAmount; }

    public String getDisputeStatus() { return disputeStatus; }
    public void setDisputeStatus(String disputeStatus) { this.disputeStatus = disputeStatus; }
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

