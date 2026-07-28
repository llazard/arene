import main.Archer;
import main.Mage;
import main.Warrior;

public class Main {

    public static void main(String[] args) {
        Warrior bjorn = new Warrior("Bjorn", 100, 22, 10, 15);
        Mage lyra = new Mage("Lyra", 90, 16, 20, 40);
        Archer sylve = new Archer("Sylve", 95, 19, 23, 25);

        System.out.println(bjorn.getInformation());
        System.out.println(lyra.getInformation());
        System.out.println(sylve.getInformation());
    }
}
