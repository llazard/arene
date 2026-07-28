package test;

import main.Archer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ArcherTest {

    @Test
    void constructsWithValidValues() {
        Archer sylve = new Archer("Sylve", 95, 19, 23, 25);

        assertEquals("Sylve", sylve.getName());
        assertEquals(95, sylve.getHp());
        assertEquals(19, sylve.getStrength());
        assertEquals(23, sylve.getSpeed());
        assertEquals(25, sylve.getPrecision());
    }

    @Test
    void hpTooLowThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Archer("Sylve", 89, 19, 23, 25));
    }

    @Test
    void hpTooHighThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Archer("Sylve", 101, 19, 23, 25));
    }

    @Test
    void strengthTooLowThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Archer("Sylve", 95, 16, 23, 25));
    }

    @Test
    void strengthTooHighThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Archer("Sylve", 95, 22, 23, 25));
    }

    @Test
    void speedTooLowThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Archer("Sylve", 95, 19, 20, 25));
    }

    @Test
    void speedTooHighThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Archer("Sylve", 95, 19, 26, 25));
    }

    @Test
    void precisionTooLowThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Archer("Sylve", 95, 19, 23, 19));
    }

    @Test
    void precisionTooHighThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Archer("Sylve", 95, 19, 23, 31));
    }
}
