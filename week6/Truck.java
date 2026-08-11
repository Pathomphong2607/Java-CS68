package week6;

public class Truck extends Vehicle{

    public Truck(String brand){
        super(brand);
    }
    
    public void startEngine(){
        System.out.println(brand+" : truck Engine Started");
    }
    public void stopEngine(){
        System.out.println(brand+" : truck Engine Stopped");
    }
    public void trailer(){
        System.out.println(brand +": ต่อพ่วงหลัง บรรทุกได้ 18 ตัน");
    }
}
