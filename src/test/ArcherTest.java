package test;

import main.Archer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ArcherTest {

    @Test
    void constructsWithValidValues() {
        // GIVEN des valeurs toutes valides
        String name = "Sylve";
        int hp = 95;
        int strength = 19;
        int speed = 23;
        int precision = 25;

        // WHEN je construis l'archer
        Archer sylve = new Archer(name, hp, strength, speed, precision);

        // THEN l'archer porte bien ces valeurs
        assertEquals(name, sylve.getName());
        assertEquals(hp, sylve.getHp());
        assertEquals(strength, sylve.getStrength());
        assertEquals(speed, sylve.getSpeed());
        assertEquals(precision, sylve.getPrecision());
    }

    @Test
    void hpTooLowThrows() {
        // GIVEN un hp trop bas (89, en dessous de la borne min 90)
        int hp = 89;

        // WHEN je construis l'archer / THEN une exception est levee
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Archer("Sylve", hp, 19, 23, 25));
        assertTrue(error.getMessage().contains("hp"));
    }

    @Test
    void hpTooHighThrows() {
        // GIVEN un hp trop haut (101, au dessus de la borne max 100)
        int hp = 101;

        // WHEN je construis l'archer / THEN une exception est levee
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Archer("Sylve", hp, 19, 23, 25));
        assertTrue(error.getMessage().contains("hp"));

    }

    @Test
    void strengthTooLowThrows() {
        // GIVEN une strength trop basse (16, en dessous de la borne min 17)
        int strength = 16;

        // WHEN je construis l'archer / THEN une exception est levee
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new main.Archer("Sylve", 95, strength, 23, 25));
        assertTrue(error.getMessage().contains("strength"));
    }

    @Test
    void strengthTooHighThrows() {
        // GIVEN une strength trop haute (22, au dessus de la borne max 21)
        int strength = 22;

        // WHEN je construis l'archer / THEN une exception est levee
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Archer("Sylve", 95, strength, 23, 25));
        assertTrue(error.getMessage().contains("strength"));
    }

    @Test
    void speedTooLowThrows() {
        // GIVEN une speed trop basse (20, en dessous de la borne min 21)
        int speed = 20;

        // WHEN je construis l'archer / THEN une exception est levee
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new main.Archer("Sylve", 95, 19, speed, 25));
        assertTrue(error.getMessage().contains("speed"));
    }

    @Test
    void speedTooHighThrows() {
        // GIVEN une speed trop haute (26, au dessus de la borne max 25)
        int speed = 26;

        // WHEN je construis l'archer / THEN une exception est levee
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new main.Archer("Sylve", 95, 19, speed, 25));
        assertTrue(error.getMessage().contains("speed"));
    }

    @Test
    void precisionTooLowThrows() {
        // GIVEN une precision trop basse (19, en dessous de la borne min 20)
        int precision = 19;

        // WHEN je construis l'archer / THEN une exception est levee
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new main.Archer("Sylve", 95, 19, 23, precision));
        assertTrue(error.getMessage().contains("precision"));
    }

    @Test
    void precisionTooHighThrows() {
        // GIVEN une precision trop haute (31, au dessus de la borne max 30)
        int precision = 31;

        // WHEN je construis l'archer / THEN une exception est levee
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new main.Archer("Sylve", 95, 19, 23, precision));
        assertTrue(error.getMessage().contains("precision"));
    }

    @Test
    void laCapaciteSpecialeEstSpeedPlusStrengthDiviseParDeux() {
        Archer sylve = new Archer("Sylve", 95, 19, 23, 25);

        assertEquals(32, sylve.specialAbility());
    }

    @Test
    void laProuesseEstPrecisionDiviseParCinq() {
        Archer sylve = new Archer("Sylve", 95, 19, 23, 25);

        assertEquals(5, sylve.feat());
    }

    @Test
    void leModificateurEstCeluiParDefautSpeedDiviseParDix() {
        Archer sylve = new Archer("Sylve", 95, 19, 23, 25);

        assertEquals(2, sylve.modifier());
    }

    @Test
    void laPuissanceEstLaSommeDeTout() {
        Archer sylve = new Archer("Sylve", 95, 19, 23, 25);

        assertEquals(176, sylve.power());
    }
}
