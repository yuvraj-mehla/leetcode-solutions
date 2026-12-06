package arrays;

import java.util.ArrayList;

public class leetcode_1773 {
    public static void main(String[] args) {
        ArrayList<String[]> item = new ArrayList<>();
        item.add(new String[]{"phone","blue","pixel"});
        item.add(new String[]{"computer","silver","lenovo"});
        item.add(new String[]{"phone","gold","iphone"});

        String rulekey = "color";
        String rulevalue = "silver";

        System.out.println(countMatches(item , rulekey , rulevalue));

    }
    static int countMatches(ArrayList<String[]> items, String ruleKey, String ruleValue){
        int count = 0;

        for (String[] item : items){
            if (ruleKey.equals("type") && item[0].equals(ruleValue)){
                count ++;
            } else if (ruleKey.equals("color") && item[1].equals(ruleValue)) {
                count++;
            } else if (ruleKey.equals("name") && item[2].equals(ruleValue)) {
                count++;
            }

        }
        return count;


    }
}
