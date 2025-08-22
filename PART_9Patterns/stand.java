package PART_9Patterns;

public class stand {
    public static void main(String[] args) {
        int r=6;
        int stars=5;
        
        for(int i=0;i<=r;i++){
            for(int j=0;j<r-i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<stars;j++){
                System.out.print("*");
            }
            System.out.println();
        }
       
       
    }  
}
