package PART_4Strings;
import java.util.Scanner;

public class way2palindrome {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        System.out.print("Enter String:");
        String str=sc.nextLine();

        int n=str.length();

        boolean isPalindrome=true;

        for(int i=0;i<n/2;i++){
            if(str.charAt(i)!=str.charAt(n-i-1)){
                isPalindrome=false;
                break;
            }
        }

        if(isPalindrome){
            System.out.println("YES Its Palindrome!!!");
        }else{
            System.out.println("NO its not a Palindrome");
         }

        sc.close();

        
    }
    
}
