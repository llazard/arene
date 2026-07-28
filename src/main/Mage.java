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

    public Mage(String name, int hp, int strength, int speed, int mana) {
        super(name, hp, strength, speed);
        if (hp < HP_MIN || hp > HP_MAX) {
            throw new IllegalArgumentException("hp doit etre compris entre " + HP_MIN + " et " + HP_MAX);
        }
        if (strength < STRENGTH_MIN || strength > STRENGTH_MAX) {
            throw new IllegalArgumentException("strength doit etre compris entre " + STRENGTH_MIN + " et " + STRENGTH_MAX);
        }
        if (speed < SPEED_MIN || speed > SPEED_MAX) {
            throw new IllegalArgumentException("speed doit etre compris entre " + SPEED_MIN + " et " + SPEED_MAX);
        }
        if (mana < MANA_MIN || mana > MANA_MAX) {
            throw new IllegalArgumentException("mana doit etre compris entre " + MANA_MIN + " et " + MANA_MAX);
        }
        this.mana = mana;
    }

    public int getMana() {
        return mana;
    }

    @Override
    public String getInformation() {
        return super.getInformation() + ", mana=" + mana;
    }
}
