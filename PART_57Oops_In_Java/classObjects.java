package PART_57Oops_In_Java;
class Car{
        Car(){         //constructor
            System.out.println("Car is driving...");
        }

        String brand;
        int speed;

        void drive(){
            System.out.println(brand+" is drive at "+speed+"Kmph");
        }
    }

public class classObjects {
    
    public static void main(String[] args) {
        Car myCar=new Car();

        myCar.brand="Toyota";
        myCar.speed=120;

        System.out.println(myCar.brand);
        myCar.drive();
  
    }
    
}
