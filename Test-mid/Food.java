public abstract class Food {
    protected String name;
    
    public Food(String name){
        this.name = name;
    }
    
    public void showInfo(){
        System.out.println(name+ " : price");
    }
    public void cooking(){
        System.out.println(name+" Food is cooking");
    }
    public void served(){
        System.out.println(name+ ": served");
    }
}
