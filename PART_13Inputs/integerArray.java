package PART_13Inputs;
import java.util.*;
public class integerArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter size:");
        int size=sc.nextInt();

        int arr[]=new int[size];

        System.out.print("Enter "+size+" elements:");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
            System.out.print(arr[i]+" ");
        }
        sc.close();
        
    }
    
}
