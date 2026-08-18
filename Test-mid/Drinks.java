public class Drinks extends Food implements Drink {
    public Drinks(String name){
        super(name);
    }
    @Override
    public void showInfo(){
        System.out.println(name+" : 20 บาท");
    }
    @Override
    public void Drinks(){
        System.out.println(name + " : is a drink"); 
    }
    public void mixdrink(){
        System.out.println(name+" : กำลังชงน้ำ");
    }
    public void servedcold(){
        System.out.println(name+" : เสิร์ฟตอนเครื่องดื่มยังเย็น");
    }
}