package PART_6AsciiValues;
import java.util.Scanner;
public class scoreOfStringFun {
    public static int solution(String s){
        int sum=0;

        for(int i=0;i<s.length()-1;i++){
            int score=Math.abs(s.charAt(i)-s.charAt(i+1));
            sum+=score;
        }
        
        System.out.println("Output: "+sum);
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Input : ");
        String s=sc.nextLine();

        solution(s);
        
        sc.close();
        
        
    }
    
}
