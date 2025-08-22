package PART_9Patterns;

public class stand2 {
    public static void main(String[] args) {
        int rows=6;
        int stars=5;

        for(int i=0;i<rows;i++){
            for(int j=0;j<rows-1-i;j++){
                System.out.print(" ");
            }
            for(int k=0;k<stars;k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
}
