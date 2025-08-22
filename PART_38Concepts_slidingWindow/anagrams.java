package PART_38Concepts_slidingWindow;
import java.util.*;
public class anagrams {
    public static boolean anagram(String s,String t){
        char[] sArray=s.toCharArray();
        char[] tArray=t.toCharArray();

        Arrays.sort(sArray);
        Arrays.sort(tArray);

        return Arrays.equals(sArray,tArray);


    }
    public static void main(String[] args) {
        String s="anagram";
        String t="nagaram";
        System.out.println(anagram(s,t));
    }
    
}
