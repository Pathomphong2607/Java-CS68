public class Friedrice extends Food{
    public Friedrice(String name){
        super(name);
    }
    @Override
    public void showInfo(){
        System.out.println(name+" : 60 บาท");
    }
    public void cookrice(){
        System.out.println(name+" : กำลังหุงข้าว");
    }
    @Override
    public void cooking(){
        System.out.println(name+" : กำลังทำอาหาร");
    }
    public void servedhot(){
        System.out.println(name+" : เสิร์ฟอาหารตอนยังร้อนๆ");
    }
}