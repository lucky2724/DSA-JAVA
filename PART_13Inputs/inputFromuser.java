package PART_13Inputs;
import java.util.Scanner;
public class inputFromuser {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter your integer:");
        int num=sc.nextInt();

        System.out.print("Enter your integer:");
        int num2=sc.nextInt();
        
        sc.nextLine();

        System.out.print("Enter your String:");
        String name=sc.nextLine();

        System.out.print("Enter your String:");
        String name2=sc.nextLine();

        System.out.println(name);
        System.out.println(num+4);
        System.out.println(num2);
        System.out.println(name2);
        sc.close();
        
    }
    
}
