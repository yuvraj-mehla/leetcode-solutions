package arrays;

import java.util.ArrayList;

public class leetcode_1431 {
    public static void main(String[] args) {
        int[] candies = {2,3,5,1,3};
        int extra = 3;

        System.out.println(kidsWithMaxCandies(candies , extra));

    }
    static ArrayList<Boolean> kidsWithMaxCandies(int[] candies , int extra)
    {
        ArrayList<Boolean> result = new ArrayList<>();
        int max = 0;
        for (int i = 0; i < candies.length; i++) {
            if(candies[i] > max){
                max = candies[i];
            }
        }

        for (int i = 0 ; i < candies.length; i++ ){
            if(candies[i] + extra >= max ){
                result.add(true);
            }
            else{
                result.add(false);
            }
        }
        return result;
    }
}

