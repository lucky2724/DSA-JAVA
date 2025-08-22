package PART_13Inputs;
import java.util.Scanner;
public class integerInput {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter your integer input:");
        int n=sc.nextInt();

        System.out.println(n);

        sc.close();
    }
    
}
