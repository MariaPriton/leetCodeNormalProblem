import java.util.Arrays;

public class OddEven {
    public static void main(String[] args) {
//        List<Integer> input = List.of(1,4,2,5,3,6);
//        List<Integer> even = input.stream().filter(i->i%2==0).sorted(Comparator.reverseOrder()).toList();
//        List<Integer> odd = input.stream().filter(i->i%2!=0).sorted().toList();
//        List<Integer> output = new ArrayList<>();
//        output.addAll(odd);
//        output.addAll(even);
//
//        System.out.println(even);
//        System.out.println(odd);
//        System.out.println(output);


//Without using the Util Package but this is Inefficient because we creating too much array
        int [] input = {2,4,1,5,3,6};
        int [] odd = new int[0];
        int [] even = new int[0];


//        insert the filtered data in to the every new array
        for(int i=0;i< input.length;i++){
            if(input[i]%2==0){
                int[] newArray = new int[even.length+1];
                for(int j=0;j< even.length;j++){
                    newArray[j]=even[j];
                }
                newArray[even.length]=input[i];
                even=newArray;
            }
            else{
                int[] newArray = new int[odd.length+1];
                for(int j=0;j< odd.length;j++){
                    newArray[j]=odd[j];
                }
                newArray[odd.length]=input[i];
                odd=newArray;
            }
        }

        for(int i = 0;i<odd.length;i++){
            for(int j =i+1 ; j< odd.length;j++){
                int current = odd[i];
                int compare = odd[j];
                if(current>compare){
                    odd[i]=compare;
                    odd[j]=current;
                }
            }
        }

        for(int i = 0;i<even.length;i++){
            for(int j =i+1 ; j< even.length;j++){
                int current = even[i];
                int compare = even[j];
                if(current<compare){
                    even[i]=compare;
                    even[j]=current;
                }
            }
        }
        int[] output = new int[input.length];
        for(int i = 0;i< odd.length;i++){
            output[i]=odd[i];
        }
        for(int i = odd.length;i< odd.length+even.length;i++){
            output[i]=even[i-odd.length];
        }


//        This is the Efficient Code
       /* int[] input = {2, 4, 1, 5, 3, 6};

        // Step 1: Count odds and evens
        int oddCount = 0, evenCount = 0;
        for (int num : input) {
            if (num % 2 == 0) evenCount++;
            else oddCount++;
        }

        // Step 2: Allocate arrays of exact size
        int[] odd = new int[oddCount];
        int[] even = new int[evenCount];

        // Step 3: Fill arrays
        int oi = 0, ei = 0;
        for (int num : input) {
            if (num % 2 == 0) {
                even[ei++] = num;
            } else {
                odd[oi++] = num;
            }
        }

        // Step 4: Sort odd ascending
        sortAscending(odd);

        // Step 5: Sort even descending
        sortDescending(even);

        // Step 6: Merge into output
        int[] output = new int[input.length];
        int index = 0;
        for (int i = 0; i < odd.length; i++) {
            output[index++] = odd[i];
        }
        for (int i = 0; i < even.length; i++) {
            output[index++] = even[i];
        }

        // Print result
        for (int num : output) {
            System.out.print(num + " ");
        }
    }

    // Helper: Ascending sort
    private static void sortAscending(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }

    // Helper: Descending sort
    private static void sortDescending(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] < arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }
*/







    }
}
