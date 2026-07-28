package main;

/**
 * main.Mage : hp 88-98, strength 14-18, speed 18-22, mana 32-48.
 */
public class Mage extends Fighter {

    private static final int HP_MIN = 88;
    private static final int HP_MAX = 98;
    private static final int STRENGTH_MIN = 14;
    private static final int STRENGTH_MAX = 18;
    private static final int SPEED_MIN = 18;
    private static final int SPEED_MAX = 22;
    private static final int MANA_MIN = 32;
    private static final int MANA_MAX = 48;

    private final int mana;

    public Mage(String name, int hp, int strength, int speed, int mana, Element element) {
        super(name, hp, strength, speed, element);
        validateAttribute(hp, HP_MIN, HP_MAX, "hp");
        validateAttribute(strength, STRENGTH_MIN, STRENGTH_MAX, "strength");
        validateAttribute(speed, SPEED_MIN, SPEED_MAX, "speed");
        validateAttribute(mana, MANA_MIN, MANA_MAX, "mana");
        this.mana = mana;
    }

    public int getMana() {
        return mana;
    }

    @Override
    public int specialAbility() {
        return getSpeed() * 2;
    }

    @Override
    public int feat() {
        return mana / 8;
    }

    @Override
    public String getInformation() {
        return super.getInformation() + ", mana=" + mana;
    }
}
