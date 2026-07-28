package main;

/**
 * main.Archer : hp 90-100, strength 17-21, speed 21-25, precision 20-30.
 */
public class Archer extends Fighter {

    private static final int HP_MIN = 90;
    private static final int HP_MAX = 100;
    private static final int STRENGTH_MIN = 17;
    private static final int STRENGTH_MAX = 21;
    private static final int SPEED_MIN = 21;
    private static final int SPEED_MAX = 25;
    private static final int PRECISION_MIN = 20;
    private static final int PRECISION_MAX = 30;

    private final int precision;

    public Archer(String name, int hp, int strength, int speed, int precision) {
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
        if (precision < PRECISION_MIN || precision > PRECISION_MAX) {
            throw new IllegalArgumentException("precision doit etre compris entre " + PRECISION_MIN + " et " + PRECISION_MAX);
        }
        this.precision = precision;
    }

    public int getPrecision() {
        return precision;
    }

    @Override
    public String getInformation() {
        return super.getInformation() + ", precision=" + precision;
    }
}
