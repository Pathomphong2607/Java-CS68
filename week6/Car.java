package week6;

public class Car extends Vehicle{
    
    public Car(String brand){
        super(brand);
    }
    public void startEngine(){
        System.out.println(brand +": Car Engine Started");
    }
    public void stopEngine(){
        System.out.println(brand +": Car Engine Stopped");
    }
    public void turnLeft(){
        System.out.println(brand +": Car Turn Left");
    }
    public void turnRight(){
        System.out.println(brand +": Car Turn Right");
    }
}

