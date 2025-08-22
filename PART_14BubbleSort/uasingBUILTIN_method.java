package PART_14BubbleSort;
import java.util.*;
public class uasingBUILTIN_method {
    public static void main(String[] args) {
        String arr[]={"banana", "cherry", "apple","dog"};  ///also used strings

        Arrays.sort(arr);
       //Arrays.sort(arr,Collections.reverseOrder());

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    
    
}
