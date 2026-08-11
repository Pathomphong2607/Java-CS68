import javax.sound.sampled.*;
import java.io.File;
public class Cat extends Animal{

    private String color;

    public Cat(String name, int age, String color){
        super(name, age);
        this.color = color;    
    }

    public void meaw(){
        System.out.println(name+" กำลังร้อง เหมียว เหมียว");
    }

    public void showColor (){
        System.out.println(" สี : "+color);
    }
    @Override
    public void makeSound() {
        try {
            File file = new File("แมว.wav");
            AudioInputStream audio = AudioSystem.getAudioInputStream(file);
            Clip clip = AudioSystem.getClip();
            clip.open(audio);
            clip.start();
        } 
        catch (Exception e) {
            System.out.println(name+"เหมียว เหมียว");
        }
    }
}
