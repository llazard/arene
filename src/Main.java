import main.*;
import main.Ranking;

void main() {
        Warrior bjorn = new Warrior("Bjorn", 100, 22, 10, 15, Element.FIRE);
        System.out.println(bjorn.getInformation());

        Mage lyra = new Mage("Lyra", 90, 16, 20, 40, Element.ICE);
        System.out.println(lyra.getInformation());
        Archer sylve = new Archer("Sylve", 95, 19, 23, 25, Element.NATURE);
        System.out.println(sylve.getInformation());

        Ranking bjornVsLyra = FightManager.fight1v1(bjorn, lyra);
        System.out.println(bjornVsLyra.getInformation());

        Ranking bjornVsSylve = FightManager.fight1v1(bjorn, sylve);
        System.out.println(bjornVsSylve.getInformation());

        Ranking lyraVsSylve = FightManager.fight1v1(lyra, sylve);
        System.out.println(lyraVsSylve.getInformation());
    }

