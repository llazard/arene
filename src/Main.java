import main.Archer;
import main.Fighter;
import main.FightManager;
import main.Mage;
import main.Ranking;
import main.Warrior;

    void main() {
        Warrior bjorn = new Warrior("Bjorn", 100, 22, 10, 15);
        System.out.println(bjorn.getInformation());
        Mage lyra = new Mage("Lyra", 90, 16, 20, 40);
        System.out.println(lyra.getInformation());
        Archer sylve = new Archer("Sylve", 95, 19, 23, 25);
        System.out.println(sylve.getInformation());


        Ranking fight1 = FightManager.fight1v1(bjorn, lyra);

        System.out.println(fight1.getInformation());
    FightManager.fight1v1(bjorn, sylve);
         FightManager.fight1v1(lyra, sylve);
    }

