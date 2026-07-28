package test;

import main.Mage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MageTest {

    @Test
    void unMageValideSeConstruitAvecLesBonnesValeurs() {
        Mage lyra = new Mage("Lyra", 90, 16, 20, 40);

        assertEquals("Lyra", lyra.getName());
        assertEquals(90, lyra.getHp());
        assertEquals(16, lyra.getStrength());
        assertEquals(20, lyra.getSpeed());
        assertEquals(40, lyra.getMana());
    }

    @Test
    void hpTropBasRefuse() {
        assertThrows(IllegalArgumentException.class,
                () -> new Mage("Lyra", 87, 16, 20, 40));
    }

    @Test
    void hpTropHautRefuse() {
        assertThrows(IllegalArgumentException.class,
                () -> new Mage("Lyra", 99, 16, 20, 40));
    }

    @Test
    void strengthTropBasseRefuse() {
        assertThrows(IllegalArgumentException.class,
                () -> new Mage("Lyra", 90, 13, 20, 40));
    }

    @Test
    void strengthTropHauteRefuse() {
        assertThrows(IllegalArgumentException.class,
                () -> new Mage("Lyra", 90, 19, 20, 40));
    }

    @Test
    void speedTropBasseRefuse() {
        assertThrows(IllegalArgumentException.class,
                () -> new Mage("Lyra", 90, 16, 17, 40));
    }

    @Test
    void speedTropHauteRefuse() {
        assertThrows(IllegalArgumentException.class,
                () -> new Mage("Lyra", 90, 16, 23, 40));
    }

    @Test
    void manaTropBasRefuse() {
        assertThrows(IllegalArgumentException.class,
                () -> new Mage("Lyra", 90, 16, 20, 31));
    }

    @Test
    void manaTropHautRefuse() {
        assertThrows(IllegalArgumentException.class,
                () -> new Mage("Lyra", 90, 16, 20, 49));
    }
}
