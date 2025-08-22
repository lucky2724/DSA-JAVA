package PART_6AsciiValues;
import java.util.Scanner;
public class scoreOfString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Input s: ");
        String s=sc.nextLine();
        int score=0;
        

        for(int i=0;i<s.length()-1;i++){
           int  n=Math.abs(s.charAt(i)-s.charAt(i+1));
           score+=n;
        }

        System.out.println("Output: "+score);
        sc.close();
        
    }
    
}
