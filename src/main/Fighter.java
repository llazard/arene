package main;

/**
 * Classe mere de tous les combattants.
 * Elle porte ce qui est commun aux trois ecoles : le nom et les trois statistiques de base.
 */
public abstract class Fighter {

    private final String name;
    private final int hp;
    private final int strength;
    private final int speed;

    protected Fighter(String name, int hp, int strength, int speed) {
        this.name = name;
        this.hp = hp;
        this.strength = strength;
        this.speed = speed;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getStrength() {
        return strength;
    }

    public int getSpeed() {
        return speed;
    }

    // Chaque ecole ajoute son propre attribut a cette description en redefinissant cette methode.
    public String getInformation() {
        return name + " : hp=" + hp + ", strength=" + strength + ", speed=" + speed;
    }
}
