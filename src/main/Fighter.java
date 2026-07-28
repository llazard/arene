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
    private final Element element;

    protected Fighter(String name, int hp, int strength, int speed, Element element) {
        this.name = name;
        this.hp = hp;
        this.strength = strength;
        this.speed = speed;
        this.element = element;
    }

    public static void validateAttribute(int attributeValue, int minBound, int maxBound, String attributeType) {
        if (attributeValue < minBound || attributeValue > maxBound) {
            throw new IllegalArgumentException(attributeType +" doit etre compris entre " + minBound + " et " + maxBound);
        }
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

    public Element getElement() {
        return element;
    }

    // Formule propre a chaque ecole : pas de valeur par defaut qui aurait du sens ici.
    public abstract int specialAbility();

    // Formule propre a chaque ecole, appliquee a son attribut propre (rage, mana, precision...).
    public abstract int feat();

    // Valeur par defaut commune a deux ecoles sur trois : seul le Guerrier la redefinit.
    public int modifier() {
        return speed / 10;
    }

    // Ecrite une seule fois : elle donne pourtant un resultat different pour chaque ecole,
    // car specialAbility() et feat() sont redefinies plus bas dans la hierarchie (polymorphisme).
    public int power() {
        return hp + strength + speed + specialAbility() + feat() + modifier();
    }

    // Chaque ecole ajoute son propre attribut a cette description en redefinissant cette methode.
    public String getInformation() {
        return name + " : hp=" + hp + ", strength=" + strength + ", speed=" + speed
                + ", element=" + element
                + ", specialAbility=" + specialAbility() + ", feat=" + feat()
                + ", modifier=" + modifier() + ", power=" + power();
    }
}
