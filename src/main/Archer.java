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

    public Archer(String name, int hp, int strength, int speed, int precision, Element element) {
        super(name, hp, strength, speed, element);
        validateAttribute(hp, HP_MIN, HP_MAX, "hp");
        validateAttribute(strength, STRENGTH_MIN, STRENGTH_MAX, "strength");
        validateAttribute(speed, SPEED_MIN, SPEED_MAX, "speed");
        validateAttribute(precision, PRECISION_MIN, PRECISION_MAX, "precision");
        this.precision = precision;
    }

    public int getPrecision() {
        return precision;
    }

    @Override
    public int specialAbility() {
        return getSpeed() + getStrength() / 2;
    }

    @Override
    public int feat() {
        return precision / 5;
    }

    @Override
    public String getInformation() {
        return super.getInformation() + ", precision=" + precision;
    }
}
