package test;

import main.Warrior;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class WarriorTest {

    @Test
    void unGuerrierValideSeConstruitAvecLesBonnesValeurs() {
        Warrior bjorn = new Warrior("Bjorn", 100, 22, 10, 15);

        assertEquals("Bjorn", bjorn.getName());
        assertEquals(100, bjorn.getHp());
        assertEquals(22, bjorn.getStrength());
        assertEquals(10, bjorn.getSpeed());
        assertEquals(15, bjorn.getRage());
    }

    @Test
    void hpTropBasRefuse() {
        assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 95, 22, 10, 15));
    }

    @Test
    void hpTropHautRefuse() {
        assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 107, 22, 10, 15));
    }

    @Test
    void strengthTropBasseRefuse() {
        assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 100, 19, 10, 15));
    }

    @Test
    void strengthTropHauteRefuse() {
        assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 100, 25, 10, 15));
    }

    @Test
    void speedTropBasseRefuse() {
        assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 100, 22, 7, 15));
    }

    @Test
    void speedTropHauteRefuse() {
        assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 100, 22, 13, 15));
    }

    @Test
    void rageTropBasseRefuse() {
        assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 100, 22, 10, 11));
    }

    @Test
    void rageTropHauteRefuse() {
        assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 100, 22, 10, 19));
    }
}
