
public class Main {
    
    public static void main(String[] args){
        Dog dog = new Dog("Doodee", 3,"Poodle");

        System.out.println("========== Dog ===========");
        dog.showInfo();
        dog.makeSound();
        dog.bark();
        dog.eat();
        dog.sleep();
        dog.showBreed();
        dog.excrete();
        //------------------------------------------------------------------------------

        Cat cat = new Cat("Jiejee",9,"White-Black");
        System.out.println("========== Cat ===========");
        cat.showInfo();
        cat.makeSound();
        cat.meaw();
        cat.eat();
        cat.excrete();
        cat.showColor();
        cat.sleep();

        Monkey monkey = new Monkey("Jojo", 4);
        System.out.println("========== Monkey ==========");
        monkey.showInfo();
        monkey.makeSound();
        monkey.Jiakjiak();
        monkey.climbTree();
        monkey.jump();
        monkey.eatBanana();
        monkey.swing();

        System.out.println();

        Chicken chicken = new Chicken("Kookai", 2);
        System.out.println("========== Chicken ==========");
        chicken.showInfo();
        chicken.makeSound();
        chicken.Aekaek();
        chicken.layEgg();
        chicken.peckFood();
        chicken.flapWings();
        chicken.scratchGround();
    }
}
