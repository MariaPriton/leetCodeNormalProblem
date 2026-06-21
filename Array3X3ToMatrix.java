public class Array3X3ToMatrix {

    public static void main(String[] args) {

        int[] in = {1,2,3,4,5,6,7,8,9};
        getConvertList(in);
    }

    public static int[][] getConvertList(int[] in){
        int[][] result = new int[3][3];

        int index1 = 0;
        int index2 = 0;
        for (int i=1;i<=in.length;i++){

            result[index1][index2] = in[i-1];
            index2++;
            if(i%3==0){
                index1++;
                index2=0;
            }
        }
        return result;
    }
}
