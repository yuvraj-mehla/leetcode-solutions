package arrays;

import kotlin.text.UStringsKt;

public class leetcode_1832 {
    public static void main(String[] args) {
        String sent = "thequickbrownfoxjumpsoverthelazydog";

        System.out.println(pangram(sent));

    }
    static boolean pangram(String sentance){
        boolean[] seen = new boolean[26];
        for (int i = 0; i<sentance.length(); i++){
            char ch = Character.toLowerCase(sentance.charAt(i));

            if ( ch >= 'a' && ch <= 'z'){
                seen[ch-'a'] = true;
            }
        }
        for (boolean b : seen){
            if(!b) return false;

        }
    return true;
    }

}
