package test;

import main.Warrior;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class WarriorTest {

    @Test
    void constructsWithValidValues() {
        Warrior bjorn = new Warrior("Bjorn", 100, 22, 10, 15);

        assertEquals("Bjorn", bjorn.getName());
        assertEquals(100, bjorn.getHp());
        assertEquals(22, bjorn.getStrength());
        assertEquals(10, bjorn.getSpeed());
        assertEquals(15, bjorn.getRage());
    }

    @Test
    void hpTooLowThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 95, 22, 10, 15));
    }

    @Test
    void hpTooHighThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 107, 22, 10, 15));
    }

    @Test
    void strengthTooLowThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 100, 19, 10, 15));
    }

    @Test
    void strengthTooHighThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 100, 25, 10, 15));
    }

    @Test
    void speedTooLowThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 100, 22, 7, 15));
    }

    @Test
    void speedTooHighThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 100, 22, 13, 15));
    }

    @Test
    void rageTooLowThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 100, 22, 10, 11));
    }

    @Test
    void rageTooHighThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 100, 22, 10, 19));
    }
}
