package arrays;

public class leetcode_1732 {
    public static void main(String[] args) {
        int[] gain = {-4,-3,-2,-1,4,3,2};
        System.out.println(largestAltitude(gain));

    }
    static int largestAltitude(int[] gain){
        int[] result = new int[gain.length + 1];

        for (int i = 0 ; i < gain.length; i++ ){
            result[i+1] = gain[i]+result[i];
        }
        int max = 0;
        for (int i : result){
            max = Math.max(max,i);
        }
        return max;
    }
}
