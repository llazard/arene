package test;

import main.Element;
import main.Warrior;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WarriorTest {

    @Test
    void constructsWithValidValues() {
        Warrior bjorn = new Warrior("Bjorn", 100, 22, 10, 15, Element.FIRE);

        assertEquals("Bjorn", bjorn.getName());
        assertEquals(100, bjorn.getHp());
        assertEquals(22, bjorn.getStrength());
        assertEquals(10, bjorn.getSpeed());
        assertEquals(15, bjorn.getRage());
        assertEquals(Element.FIRE, bjorn.getElement());

        assertEquals(34, bjorn.specialAbility());
        assertEquals(5, bjorn.feat());
        assertEquals(3, bjorn.modifier());
        assertEquals(174, bjorn.power());
    }

    @Test
    void hpTooLowThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 95, 22, 10, 15, Element.FIRE));
        assertTrue(error.getMessage().contains("hp"));
    }

    @Test
    void hpTooHighThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 107, 22, 10, 15, Element.FIRE));
        assertTrue(error.getMessage().contains("hp"));
    }

    @Test
    void strengthTooLowThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 100, 19, 10, 15, Element.FIRE));
        assertTrue(error.getMessage().contains("strength"));
    }

    @Test
    void strengthTooHighThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 100, 25, 10, 15, Element.FIRE));
        assertTrue(error.getMessage().contains("strength"));
    }

    @Test
    void speedTooLowThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 100, 22, 7, 15, Element.FIRE));
        assertTrue(error.getMessage().contains("speed"));
    }

    @Test
    void speedTooHighThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 100, 22, 13, 15, Element.FIRE));
        assertTrue(error.getMessage().contains("speed"));
    }

    @Test
    void rageTooLowThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 100, 22, 10, 11, Element.FIRE));
        assertTrue(error.getMessage().contains("rage"));
    }

    @Test
    void rageTooHighThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 100, 22, 10, 19, Element.FIRE));
        assertTrue(error.getMessage().contains("rage"));
    }
}
