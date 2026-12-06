package arrays;

import java.util.Arrays;

public class leetcode_1365 {
    public static void main(String[] args) {

        int[] num = {8,1,2,2,3};
        System.out.println(Arrays.toString(smallerNumberThanCurrent(num)));
    }

    static int[] smallerNumberThanCurrent(int[] nums){
        int[] ans = new int[nums.length];

        for (int i = 0 ; i < nums.length; i++){
            int count = 0;
            for (int j = 0 ; j < nums.length; j++){
                if(nums[j] < nums[i]){
                    count++;
                }
            }
            ans[i] = count;
        }
        return ans;
    }
}
