package arrays;

public class leetcode_1512 {
    public static void main(String[] args) {
        int[] nums = {1,2,3,1,1,3};

        System.out.println(identicalPairs(nums));
    }

    static int identicalPairs(int[] num){
        int goodPair = 0;
        for (int i = 0 ; i < num.length ; i ++){
            for (int j = i+1; j < num.length ; j++){
                if(num[i] == num[j]){
                    goodPair++;
                }
            }
        }
        return goodPair;
    }
}
