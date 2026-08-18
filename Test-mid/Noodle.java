public class Noodle extends Food {
    public Noodle(String name){
        super(name);
    }
    @Override
    public void showInfo(){
        System.out.println(name+" : 50 บาท");
    }
    public void blanch(){
        System.out.println(name+" : กำลังลวกเส้น");
    }
    @Override
    public void cooking(){
        System.out.println(name+" : กำลังทำอาหาร");
    }
    public void season(){
        System.out.println(name+" : ปรุงรสด้วยตนเอง");
    }
    public void servedhot(){
        System.out.println(name+" : เสิร์ฟอาหารตอนยังร้อนๆ");
    }
}