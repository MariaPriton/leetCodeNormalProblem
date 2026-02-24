public class MergeSortedArray {


    /*
    You are given two integer arrays nums1 and nums2, sorted in non-decreasing order, and two integers m and n, representing the number of elements in nums1 and nums2 respectively.

Merge nums1 and nums2 into a single array sorted in non-decreasing order.

The final sorted array should not be returned by the function, but instead be stored inside the array nums1. To accommodate this, nums1 has a length of m + n, where the first m elements denote the elements that should be merged, and the last n elements are set to 0 and should be ignored. nums2 has a length of n.
    */
    public static void main(String[] args) {
        int[] nums1={1,2,3,0,0,0};
        int[] nums2={2,5,6};

        merge(nums1,3,nums2,3);
//       Note: If multiply exceeded the int limit the answer will be negative
    }
//    this is for create new array and merge the value
    public static void mergeWithnewarray(int[] nums1, int m, int[] nums2, int n) {
        int[] mergedData = new int[m+n];
        int index = 0;
        for(int i =0;i<nums1.length;i++){
            if(nums1[i]!=0){
                mergedData[index++]=nums1[i];
            }
        }
        for(int i =0;i<nums2.length;i++){
            if(nums2[i]!=0){
                mergedData[index++]=nums2[i];
            }
        }

        for(int i =0;i<mergedData.length;i++){
            for (int j=i;j<mergedData.length;j++){
                int n1=mergedData[i];
                int n2=mergedData[j];

                if(n1>n2){
                    mergedData[i]=n2;
                    mergedData[j]=n1;
                }
            }
        }
    }


//    Rearrange the num1 Array this is the expected out put
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int index = 0;
        for(int i =0;i<nums1.length;i++){
            if(nums1[i]==0 && index<nums2.length){
                nums1[i]=nums2[index++];
            }
        }

        for(int i =0;i<nums1.length;i++){
            for (int j=i;j<nums1.length;j++){
                int n1=nums1[i];
                int n2=nums1[j];

                if(n1>n2){
                    nums1[i]=n2;
                    nums1[j]=n1;
                }
            }
        }
    }


    /* This is the efficient Code
     public void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1 = m - 1;        // pointer for nums1
        int p2 = n - 1;        // pointer for nums2
        int p = m + n - 1;     // pointer for placement in nums1

        // Merge from the back
        while (p1 >= 0 && p2 >= 0) {
            if (nums1[p1] > nums2[p2]) {
                nums1[p] = nums1[p1];
                p1--;
            } else {
                nums1[p] = nums2[p2];
                p2--;
            }
            p--;
        }

        // If nums2 still has elements left
        while (p2 >= 0) {
            nums1[p] = nums2[p2];
            p2--;
            p--;
        }
    }
    */
}
