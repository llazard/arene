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

        describeDuel(bjorn, lyra, FightManager.fight1v1(bjorn, lyra));
        describeDuel(bjorn, sylve, FightManager.fight1v1(bjorn, sylve));
        describeDuel(lyra, sylve, FightManager.fight1v1(lyra, sylve));
    }

    void describeDuel(Fighter first, Fighter second, Ranking ranking) {
        if (ranking.getPoints() == 0) {
            System.out.println(first.getName() + " et " + second.getName() + " font match nul.");
            return;
        }
        Fighter loser = ranking.getFighter() == first ? second : first;
        System.out.println(ranking.getFighter().getName() + " l'emporte sur " + loser.getName()
                + " avec " + ranking.getPoints() + " points d'ecart.");
    }
