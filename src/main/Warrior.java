package main;

/**
 * Guerrier : hp 96-106, strength 20-24, speed 8-12, rage 12-18.
 */
public class Warrior extends Fighter {

    private static final int HP_MIN = 96;
    private static final int HP_MAX = 106;
    private static final int STRENGTH_MIN = 20;
    private static final int STRENGTH_MAX = 24;
    private static final int SPEED_MIN = 8;
    private static final int SPEED_MAX = 12;
    private static final int RAGE_MIN = 12;
    private static final int RAGE_MAX = 18;

    private final int rage;

    public Warrior(String name, int hp, int strength, int speed, int rage, Element element) {
        super(name, hp, strength, speed, element);
        validateAttribute(hp, HP_MIN, HP_MAX, "hp");
        validateAttribute(strength, STRENGTH_MIN, STRENGTH_MAX, "strength");
        validateAttribute(speed, SPEED_MIN, SPEED_MAX, "speed");
        validateAttribute(rage, RAGE_MIN, RAGE_MAX, "rage");
        this.rage = rage;
    }

    public int getRage() {
        return rage;
    }

    @Override
    public int specialAbility() {
        return getStrength() * 2 - getSpeed();
    }

    @Override
    public int feat() {
        return rage / 3;
    }

    // Le Guerrier est le seul a ne pas utiliser le modificateur par defaut de la classe mere.
    @Override
    public int modifier() {
        return rage / 4;
    }

    @Override
    public String getInformation() {
        return super.getInformation() + ", rage=" + rage;
    }
}
