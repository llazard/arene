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

    public Warrior(String name, int hp, int strength, int speed, int rage) {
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
        if (rage < RAGE_MIN || rage > RAGE_MAX) {
            throw new IllegalArgumentException("rage doit etre compris entre " + RAGE_MIN + " et " + RAGE_MAX);
        }
        this.rage = rage;
    }

    public int getRage() {
        return rage;
    }

    @Override
    public String getInformation() {
        return super.getInformation() + ", rage=" + rage;
    }
}
