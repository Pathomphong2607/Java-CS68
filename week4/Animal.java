public class Animal {

    protected String name;
    protected int age;

    public Animal(String name, int age){
        this.name = name;
        this.age = age;
    }

    public void eat(){
        System.out.println(" กินอาหาร");
    }

    public void sleep(){
        System.out.println(" กำลังนอน");
    }

    public void excrete(){
        System.out.println(" กำลังขับถ่าย");
    }

   
    public void makeSound(){
        System.out.println(" สัตว์กำลังส่งเสียง");
    }

    public void showInfo(){
        System.out.println("ชื่อ : " + name);
        System.out.println("อายุประมาณ : " + age + " ปี");
    }
}