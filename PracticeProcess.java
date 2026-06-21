import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;


class Singleton {

    // Volatile ensures visibility across threads
    private static volatile Singleton instance;

    // Private constructor prevents instantiation
    private Singleton() {
        System.out.println("Singleton instance created");
    }

    // Double-checked locking for thread safety and performance
    public static Singleton getInstance() {
        if (instance == null) { // First check (no locking)
            synchronized (Singleton.class) {
                if (instance == null) { // Second check (with lock)
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }

    // Example method
    public void showMessage() {
        System.out.println("Hello from Singleton!");
    }
}
public class PracticeProcess {
    public static void main(String[] args) {

        List<String> input = Arrays.asList("A","B","C","D","E","F","G","H","I","J");
        List<String> output = new ArrayList<>();

        int chunkSize = 3;
        for (int i = 0; i < input.size(); i += chunkSize) {
            int end = Math.min(i + chunkSize, input.size());
            List<String> subList = input.subList(i, end);
            // Merge into single string
            String merged = String.join(" ", subList);
            output.add(merged);
        }

        System.out.println(output);
        // Output: [A,B,C, D,E,F, G,H,I, J]

        String data = "567  444   9999";
        data = data.replaceAll("\\s","");
        System.out.println(data);
        String[] splitData = data.split("");
        Arrays.stream(splitData).forEach(i->System.out.println(i));
        List<Integer> list = List.of(23,89,80);
        list.reversed();
        Stream<Integer> stream = list.stream();
        System.out.println(stream);
        Stream<Integer> streamSort = stream.sorted();
        System.out.println(streamSort);
        List<Integer> listSort = streamSort.collect(Collectors.toList());
//        For Asc List
        System.out.println(listSort);
//        For Desc


        String s = "  abc  def\t";

        s = s.strip();

        System.out.println(s);

        // String with leading/trailing spaces and a Unicode whitespace (non-breaking space)
        String s1 = "   hello world   ";
        String s2 = "\u2005hello world\u2005"; // \u2005 is a Unicode whitespace (four-per-em space)

        // Using trim()
        System.out.println("Trim s1: [" + s1.trim() + "]");
        System.out.println("Trim s2: [" + s2.trim() + "]");

        // Using strip()
        System.out.println("Strip s1: [" + s1.strip() + "]");
        System.out.println("Strip s2: [" + s2.strip() + "]");

        int[] array = {1, 2, 3, -1, -2, 4};

        Arrays.sort(array);

        System.out.println(Arrays.toString(array));


//        Reverse Linked List
        LinkedList<Integer> ll = new LinkedList<>();

        ll.add(1);
        ll.add(2);
        ll.add(3);

        System.out.println(ll);

        LinkedList<Integer> ll1 = new LinkedList<>();


        ll.descendingIterator().forEachRemaining(ll1::add);

        System.out.println(ll1);



//        Shuffle The Array
        int[] array1 = { 1, 2, 3, 4, 5, 6, 7 };

        Random rand = new Random();

        for (int i = 0; i < array.length; i++) {
            int randomIndexToSwap = rand.nextInt(array.length);
            int temp = array1[randomIndexToSwap];
            array1[randomIndexToSwap] = array1[i];
            array1[i] = temp;
        }

        System.out.println(Arrays.toString(array));



        int choice = 2;

        int x = switch (choice) {
            case 1, 2, 3:
                yield choice;
            default:
                yield -1;
        };

        System.out.println("x = " + x); // x = 2


        String day = "TH";
        String result = switch (day) {
            case "M", "W", "F" -> "MWF";
            case "T", "TH", "S" -> "TTS";

            default -> {
                if (day.isEmpty())
                    yield "Please insert a valid day.";
                else
                    yield "Looks like a Sunday.";
            }
        };

        System.out.println(result); // TTH



        // Multiple threads accessing Singleton
        Runnable task = () -> {
            Singleton singleton = Singleton.getInstance();
            singleton.showMessage();
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();








         final Object resource1 = "Resource1";
         final Object resource2 = "Resource2";

        // Thread 1 tries to lock resource1 then resource2
        Thread t3 = new Thread(() -> {
            synchronized (resource1) {
                System.out.println("Thread 1: locked resource 1");

                try { Thread.sleep(100); } catch (InterruptedException e) {}

                synchronized (resource2) {
                    System.out.println("Thread 1: locked resource 2");
                }
            }
        });

        // Thread 2 tries to lock resource2 then resource1
        Thread t4 = new Thread(() -> {
            synchronized (resource2) {
                System.out.println("Thread 2: locked resource 2");

                try { Thread.sleep(100); } catch (InterruptedException e) {}

                synchronized (resource1) {
                    System.out.println("Thread 2: locked resource 1");
                }
            }
        });

        t3.start();
        t4.start();

    }

}
