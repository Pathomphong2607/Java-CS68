import javax.sound.sampled.*;
import java.io.File;
public class Chicken extends Animal {

    public Chicken(String name, int age) {
        super(name, age);
    }

    public void Aekaek(){
        System.out.println(name+" กำลังร้อง เอ้ก เอ้ก");
    }

    public void layEgg() {
        System.out.println(" กำลังออกไข่");
    }

    public void peckFood() {
        System.out.println( " กำลังจิกอาหาร");
    }

    public void flapWings() {
        System.out.println(" กำลังกระพือปีก");
    }

    public void scratchGround() {
        System.out.println(" กำลังคุ้ยเขี่ยพื้นหาอาหาร");
    }
    @Override
    public void makeSound() {
        try {
            File file = new File("ไก่.wav");
            AudioInputStream audio = AudioSystem.getAudioInputStream(file);
            Clip clip = AudioSystem.getClip();
            clip.open(audio);
            clip.start();
        } 
        catch (Exception e) {
            System.out.println("เอ้กอีเอ้ก เอ้ก");
        }
    }
}