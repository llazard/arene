package test;

import main.Element;
import main.Mage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MageTest {

    @Test
    void constructsWithValidValues() {
        Mage lyra = new Mage("Lyra", 90, 16, 20, 40, Element.ICE);

        assertEquals("Lyra", lyra.getName());
        assertEquals(90, lyra.getHp());
        assertEquals(16, lyra.getStrength());
        assertEquals(20, lyra.getSpeed());
        assertEquals(40, lyra.getMana());
        assertEquals(Element.ICE, lyra.getElement());

        assertEquals(40, lyra.specialAbility());
        assertEquals(5, lyra.feat());
        assertEquals(2, lyra.modifier());
        assertEquals(173, lyra.power());
    }

    @Test
    void hpTooLowThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Mage("Lyra", 87, 16, 20, 40, Element.ICE));
        assertTrue(error.getMessage().contains("hp"));
    }

    @Test
    void hpTooHighThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Mage("Lyra", 99, 16, 20, 40, Element.ICE));
        assertTrue(error.getMessage().contains("hp"));
    }

    @Test
    void strengthTooLowThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Mage("Lyra", 90, 13, 20, 40, Element.ICE));
        assertTrue(error.getMessage().contains("strength"));
    }

    @Test
    void strengthTooHighThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Mage("Lyra", 90, 19, 20, 40, Element.ICE));
        assertTrue(error.getMessage().contains("strength"));
    }

    @Test
    void speedTooLowThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Mage("Lyra", 90, 16, 17, 40, Element.ICE));
        assertTrue(error.getMessage().contains("speed"));
    }

    @Test
    void speedTooHighThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Mage("Lyra", 90, 16, 23, 40, Element.ICE));
        assertTrue(error.getMessage().contains("speed"));
    }

    @Test
    void manaTooLowThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Mage("Lyra", 90, 16, 20, 31, Element.ICE));
        assertTrue(error.getMessage().contains("mana"));
    }

    @Test
    void manaTooHighThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Mage("Lyra", 90, 16, 20, 49, Element.ICE));
        assertTrue(error.getMessage().contains("mana"));
    }
}
