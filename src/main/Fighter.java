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

    public static void validateAttribute(int attributeValue, int minBound, int maxBound, String attributeType) {
        if (attributeValue < minBound || attributeValue > maxBound) {
            throw new IllegalArgumentException(attributeType +" doit etre compris entre " + minBound + " et " + maxBound);
        }
    }
    public int getSpeed() {
        return speed;
    }

    public int getStrength() {
        return strength;
    }

    public int getHp() {
        return hp;
    }

    public String getName() {
        return name;
    }

    // Chaque ecole ajoute son propre attribut a cette description en redefinissant cette methode.
    public String getInformation() {
        return name + " : hp=" + hp + ", strength=" + strength + ", speed=" + speed;
    }

    
}
