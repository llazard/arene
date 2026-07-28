package test;

import main.Mage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MageTest {

    @Test
    void constructsWithValidValues() {
        Mage lyra = new Mage("Lyra", 90, 16, 20, 40);

        assertEquals("Lyra", lyra.getName());
        assertEquals(90, lyra.getHp());
        assertEquals(16, lyra.getStrength());
        assertEquals(20, lyra.getSpeed());
        assertEquals(40, lyra.getMana());
    }

    @Test
    void hpTooLowThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Mage("Lyra", 87, 16, 20, 40));
    }

    @Test
    void hpTooHighThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Mage("Lyra", 99, 16, 20, 40));
    }

    @Test
    void strengthTooLowThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Mage("Lyra", 90, 13, 20, 40));
    }

    @Test
    void strengthTooHighThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Mage("Lyra", 90, 19, 20, 40));
    }

    @Test
    void speedTooLowThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Mage("Lyra", 90, 16, 17, 40));
    }

    @Test
    void speedTooHighThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Mage("Lyra", 90, 16, 23, 40));
    }

    @Test
    void manaTooLowThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Mage("Lyra", 90, 16, 20, 31));
    }

    @Test
    void manaTooHighThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Mage("Lyra", 90, 16, 20, 49));
    }
}
