package PART_4Strings;
import java.util.Scanner;
public class reverseString {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);

       System.out.print("Enter a string name:");
       String str=sc.nextLine();

       String rev="";
       
       for(int i=str.length()-1;i>=0;i--){
            rev+=str.charAt(i);

       }
       System.out.println("Reversed string is:"+rev);

       sc.close();

      
}
    
}
