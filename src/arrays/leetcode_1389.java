package arrays;

import java.util.ArrayList;
import java.util.Arrays;

public class leetcode_1389 {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,0};
        int[] index = {0,1,2,3,0};
        System.out.println(Arrays.toString(targetArray(nums,index)));

    }
    static int[] targetArray (int[] nums , int[] index){
        // we have to find value of nums[i] . eg 1 , now put that value in index[i] .
        // now we have value obtained at nums[i] and index[i]
        // now insert nums[i] at index[i].
        // if element already present shift right those element/elements.



        ArrayList<Integer> list = new ArrayList<Integer>();

        for (int i = 0 ;i < nums.length ; i++ ){
            int val = nums[i];
            int pos = index[i];
            list.add(pos,val);
        }

        int[] target = new int[list.size()];

        for (int i = 0; i < list.size(); i++){
            target[i] = list.get(i);
        }

        return target;
    }
}
