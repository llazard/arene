package test;

import main.Element;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ElementTest {

    @Test
    void fireBeatsNature() {
        assertTrue(Element.FIRE.beats(Element.NATURE));
    }

    @Test
    void natureBeatsIce() {
        assertTrue(Element.NATURE.beats(Element.ICE));
    }

    @Test
    void iceBeatsFire() {
        assertTrue(Element.ICE.beats(Element.FIRE));
    }

    @Test
    void sameElementGivesNoAdvantage() {
        assertFalse(Element.FIRE.beats(Element.FIRE));
        assertFalse(Element.ICE.beats(Element.ICE));
        assertFalse(Element.NATURE.beats(Element.NATURE));
    }

    @Test
    void cycleIsAsymmetric() {
        // NATURE ne bat pas FIRE puisque c'est FIRE qui bat NATURE, et ainsi de suite.
        assertFalse(Element.NATURE.beats(Element.FIRE));
        assertFalse(Element.ICE.beats(Element.NATURE));
        assertFalse(Element.FIRE.beats(Element.ICE));
    }
}
