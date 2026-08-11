package week6;

public class Motorcycle extends Vehicle {
    
    public Motorcycle(String brand){
        super(brand);
    }
    @Override
    public void startEngine(){
        System.out.println(brand+" : Motorcycle Engine Started");
    }
    public void stopEngine(){
        System.out.println(brand+" : Motorcycle Engine Stopped");
    }
    public void fireEx(){
        System.out.println(brand+" : มีท่อไอเสียด้านท้าย");
    }
    public void wheel(){
        System.out.println(brand +": มี 2 ล้อ");
    }
}
