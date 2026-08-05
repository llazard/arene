import main.Archer;
import main.Mage;
import main.Warrior;

    void main() {
        Warrior bjorn = new Warrior("Bjorn", 100, 22, 10, 15);
        System.out.println(bjorn.getInformation());
        Mage lyra = new Mage("Lyra", 90, 16, 20, 40);
        System.out.println(lyra.getInformation());
        Archer sylve = new Archer("Sylve", 95, 19, 23, 25);
        System.out.println(sylve.getInformation());
    }
