package PART_9Patterns;

public class padukunnaScale {
    public static void main(String[] args) {
        int r=4;
        int c=15;
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print("*");
                if(j!=c-1){
                    System.out.print("-");
                }
            }
            System.out.println();
        }
    }
    
}
