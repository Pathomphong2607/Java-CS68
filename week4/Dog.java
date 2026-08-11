import javax.sound.sampled.*;
import java.io.File;
public class Dog extends Animal{
    
    private String breed;

    public Dog(String name, int age, String breed){
        super(name, age);
        this.breed = breed;
    }

    public void showBreed(){
        System.out.println(" สายพันธ์ :"+breed);
    }

    public void bark(){
        System.out.println(name+" กำลังร้อง โฮ่ง โฮ่ง");
    }

    @Override
    public void makeSound() {
        try {
            File file = new File("หมา.wav");
            AudioInputStream audio = AudioSystem.getAudioInputStream(file);
            Clip clip = AudioSystem.getClip();
            clip.open(audio);
            clip.start();
        } 
        catch (Exception e) {
            System.out.println("โฮ่ง โฮ่ง");
        }
    }
}
