public class ContainsDuplicate {
    public static void main(String[] args) {
        int[] i = {1,2,3,4,5,6,7};
        System.out.println(containsDuplicate(i));
    }

    public static boolean containsDuplicate(int[] nums) {
        for(int i=0;i< nums.length;i++){
            for(int j=i+1;j< nums.length;j++){
                if(nums[i]==nums[j]){
                    return true;
                }
            }
        }
        return false ;
    }
}
