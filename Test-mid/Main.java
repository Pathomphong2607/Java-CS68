public class Main {

    public static void main(String[] args){

        Friedrice friedrice = new Friedrice("Friedrice");
        friedrice.showInfo();
        friedrice.cookrice();
        friedrice.cooking();
        friedrice.servedhot();
        friedrice.served();
        System.out.println();
        Noodle noodle = new Noodle("Noodle");
        noodle.showInfo();
        noodle.blanch();
        noodle.cooking();
        noodle.season();
        noodle.servedhot();
        noodle.served();
        System.out.println("");
        Drinks drinks = new Drinks("Drinks");
        drinks.showInfo();
        drinks.mixdrink();
        drinks.servedcold();
        drinks.served();
    }
}