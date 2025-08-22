package PART_13Inputs;
import java.util.*;
public class stringarray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter array size:");
        int size=sc.nextInt();
        
        sc.nextLine();

        String arr[]=new String[size];

        System.out.println("Enter  "+size+" strings:");

        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextLine();
        }
       

        for(int i=0;i<arr.length;i++){
           
            System.out.println(arr[i]+" ");
        }
        sc.close();
    }
    
}
