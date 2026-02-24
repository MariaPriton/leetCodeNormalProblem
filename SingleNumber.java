public class SingleNumber {
    public static void main(String[] args) {
        int[] in = {4,1,2,1,2};
        System.out.println(singleNumber(in));
    }

    public static int singleNumber(int[] nums) {
        if (nums.length>2){
            for(int i=0;i<nums.length;i++){
                for (int j=0;j<nums.length;j++){
                    if (i!=j){
                        if(nums[i]==nums[j]){
                            break;
                        }
                        else if ((nums[i]!=nums[j] && j==nums.length-1)){
                            return nums[i];
                        }
                    }
                }
            }
        }
        return nums[nums.length-1];

    }
}
