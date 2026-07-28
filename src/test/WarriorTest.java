package test;

import main.Warrior;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 95, 22, 10, 15));
        assertTrue(error.getMessage().contains("hp"));
    }

    @Test
    void hpTooHighThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 107, 22, 10, 15));
        assertTrue(error.getMessage().contains("hp"));
    }

    @Test
    void strengthTooLowThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 100, 19, 10, 15));
        assertTrue(error.getMessage().contains("strength"));
    }

    @Test
    void strengthTooHighThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 100, 25, 10, 15));
        assertTrue(error.getMessage().contains("strength"));
    }

    @Test
    void speedTooLowThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 100, 22, 7, 15));
        assertTrue(error.getMessage().contains("speed"));
    }

    @Test
    void speedTooHighThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 100, 22, 13, 15));
        assertTrue(error.getMessage().contains("speed"));
    }

    @Test
    void rageTooLowThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 100, 22, 10, 11));
        assertTrue(error.getMessage().contains("rage"));
    }

    @Test
    void rageTooHighThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Warrior("Bjorn", 100, 22, 10, 19));
        assertTrue(error.getMessage().contains("rage"));
    }

    @Test
    void laCapaciteSpecialeEstStrengthFoisDeuxMoinsSpeed() {
        Warrior bjorn = new Warrior("Bjorn", 100, 22, 10, 15);

        assertEquals(34, bjorn.specialAbility());
    }

    @Test
    void laProuesseEstRageDiviseParTrois() {
        Warrior bjorn = new Warrior("Bjorn", 100, 22, 10, 15);

        assertEquals(5, bjorn.feat());
    }

    @Test
    void leModificateurEstRageDiviseParQuatre() {
        Warrior bjorn = new Warrior("Bjorn", 100, 22, 10, 15);

        assertEquals(3, bjorn.modifier());
    }

    @Test
    void laPuissanceEstLaSommeDeTout() {
        Warrior bjorn = new Warrior("Bjorn", 100, 22, 10, 15);

        assertEquals(174, bjorn.power());
    }
}
