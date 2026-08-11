import javax.sound.sampled.*;
import java.io.File;
public class Monkey extends Animal {

    public Monkey(String name, int age) {
        super(name, age);
    }
    
    public void Jiakjiak(){
        System.out.println(name+" กำลังร้อง เจี๊ยก เจี๊ยก");
    }

    public void climbTree() {
        System.out.println(" กำลังปีนต้นไม้");
    }

    public void jump() {
        System.out.println(" กระโดดจากกิ่งไม้หนึ่งไปอีกกิ่ง");
    }

    public void eatBanana() {
        System.out.println(" กำลังกินกล้วย");
    }

    public void swing() {
        System.out.println(" กำลังโหนเถาวัลย์");
    }

    @Override
    public void makeSound() {
        try {
            File file = new File("ลิง.wav");
            AudioInputStream audio = AudioSystem.getAudioInputStream(file);
            Clip clip = AudioSystem.getClip();
            clip.open(audio);
            clip.start();
        } 
        catch (Exception e) {
            System.out.println("อุ๊ อ๊ะ อุ๊ อ๊ะ");
        }
    }
}