package main;

/**
 * Les trois elements forment un cycle : FIRE bat NATURE, NATURE bat ICE, ICE bat FIRE.
 */
public enum Element {
    FIRE, ICE, NATURE;

    public boolean beats(Element other) {
        return (this == FIRE && other == NATURE)
                || (this == NATURE && other == ICE)
                || (this == ICE && other == FIRE);
    }
}
