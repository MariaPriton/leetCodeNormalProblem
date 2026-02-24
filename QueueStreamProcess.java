import java.util.LinkedList;
import java.util.Queue;

public class QueueStreamProcess {

    public static void main(String[] args) {
        queueWrapperClass();
        queueCustomClass();
    }

    public static void queueWrapperClass(){
        Queue<Integer> numberQueue = new LinkedList<>();

        // Add elements
        numberQueue.add(10);
        numberQueue.add(20);
        numberQueue.add(30);

        // Peek at the head
        System.out.println("Head: " + numberQueue.peek()); // 10

        // Poll (remove head)
        System.out.println("Polled: " + numberQueue.poll()); // 10

        // Iterate
        System.out.println("Remaining elements:");
        for (Integer num : numberQueue) {
            System.out.println(num);
        }

        // Check if empty
        System.out.println("Is empty? " + numberQueue.isEmpty());
    }

    public static void queueCustomClass(){
        Queue<Employee> employeeQueue = new LinkedList<>();

        // Add employees
        employeeQueue.add(new Employee("Alice", 30));
        employeeQueue.add(new Employee("Bob", 25));
        employeeQueue.add(new Employee("Charlie", 35));

        // Peek at the head
        System.out.println("Next employee: " + employeeQueue.peek());

        // Poll (remove head)
        System.out.println("Processing: " + employeeQueue.poll());

        // Iterate
        System.out.println("Remaining employees:");
        for (Employee emp : employeeQueue) {
            System.out.println(emp);
        }

        // Size
        System.out.println("Queue size: " + employeeQueue.size());

    }
}



/*
Operation	Wrapper Class (Integer)	Custom Class (Employee)
add()	queue.add(10)	queue.add(new Employee(...))
peek()	queue.peek()	queue.peek()
poll()	queue.poll()	queue.poll()
isEmpty()	queue.isEmpty()	queue.isEmpty()
size()	queue.size()	queue.size()
iterator()	for (int i : queue)	for (Employee e : queue)*/

