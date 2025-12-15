package remove_duplicates;

import java.util.Arrays;

class MainClass {
    public static void main(String[] args) {
        int[] nums = {0,0,1,1,1,2,2,3,3,4};
        System.out.println(removeDuplicates(nums));
        System.out.println(Arrays.toString(nums));

    }
    public static int removeDuplicates(int[] array){
        int res = 1;
        for(int i=0; i<array.length - 1; i++){
            if (array[i] != array[i+1]) {
                array[res] = array[i+1];
                res++;
            }
        }
        return res;
    }

}