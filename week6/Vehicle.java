package week6;

public class Vehicle {
    protected String brand;

    public Vehicle(String brand){
        this.brand = brand;

    }

    public void startEngine(){
        System.out.println(": Engine Started");
    }

    public void stopEngine(){
        System.out.println(": Engine Stopped");
    }
     public void turnLeft(){
        System.out.println(": Turn Left");
    }
    public void turnRight(){
        System.out.println(": Turn Right");
    }
}

