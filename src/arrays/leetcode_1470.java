package arrays;

import java.util.Arrays;

public class leetcode_1470 {
    public static void main(String[] args) {
        int[] arr = {2,5,1,3,4,7};
        int n =3;

        System.out.println(Arrays.toString(shuffle(arr , n)));

    }
    static int[] shuffle(int[] num , int n){
        int[] ans = new int[2*n];

        for (int i = 0; i < n; i++){
            ans[2*i] = num[i];
            ans[2*i+1] = num[n+i];
        }
        return ans;
    }
}
