package PART_16HM_Leetcode;
import java.util.*;
public class majorityElement {
    public static void main(String[] args) {
        int arr[]={3,2,33,1,2,2,2,2};
        Arrays.sort(arr);
        int n=arr.length/2;
        System.out.println(arr[n]);
       
    }
    
}
