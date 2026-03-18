package assignment2;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TomtelandTest {

    Tomteland tl = new Tomteland();

    // expected results for each elf
    List<String> uTomten = Arrays.asList("Tröger", "Trötter", "Blyger", "Dammråttan", "Skumtomten", "Glader",
            "Butter", "Rådjuret", "Nyckelpigan", "Haren", "Räven", "Gråsuggan", "Myran", "Bladlusen");
    List<String> uGlader = Arrays.asList("Tröger", "Trötter", "Blyger", "Dammråttan", "Skumtomten");
    List<String> uButter = Arrays.asList("Rådjuret", "Nyckelpigan", "Haren", "Räven", "Gråsuggan", "Myran", "Bladlusen");
    List<String> uTrotter = Arrays.asList("Dammråttan", "Skumtomten");
    List<String> uSkumtomten = Arrays.asList("Dammråttan");
    List<String> uRaven = Arrays.asList("Gråsuggan", "Myran", "Bladlusen");
    List<String> uMyran = Arrays.asList("Bladlusen");

    // these elves have no one below them, so result should always be empty
    @Test
    final void bladlusenHasNoUnderlings() {
        List<String> list = new ArrayList<>();
        List<String> underlings = tl.getUnderlings("Bladlusen", list);
        assertEquals(0, underlings.size());
    }

    @Test
    final void trogerHasNoUnderlings() {
        List<String> list = new ArrayList<>();
        List<String> underlings = tl.getUnderlings("Tröger", list);
        assertEquals(0, underlings.size());
    }

    @Test
    final void blygerHasNoUnderlings() {
        List<String> list = new ArrayList<>();
        List<String> underlings = tl.getUnderlings("Blyger", list);
        assertEquals(0, underlings.size());
    }

    @Test
    final void dammrattanHasNoUnderlings() {
        List<String> list = new ArrayList<>();
        List<String> underlings = tl.getUnderlings("Dammråttan", list);
        assertEquals(0, underlings.size());
    }

    @Test
    final void grasugganHasNoUnderlings() {
        List<String> list = new ArrayList<>();
        List<String> underlings = tl.getUnderlings("Gråsuggan", list);
        assertEquals(0, underlings.size());
    }

    @Test
    final void harenHasNoUnderlings() {
        List<String> list = new ArrayList<>();
        List<String> underlings = tl.getUnderlings("Haren", list);
        assertEquals(0, underlings.size());
    }

    @Test
    final void nyckelpiganHasNoUnderlings() {
        List<String> list = new ArrayList<>();
        List<String> underlings = tl.getUnderlings("Nyckelpigan", list);
        assertEquals(0, underlings.size());
    }

    @Test
    final void radjuretHasNoUnderlings() {
        List<String> list = new ArrayList<>();
        List<String> underlings = tl.getUnderlings("Rådjuret", list);
        assertEquals(0, underlings.size());
    }

    // these elves DO have subordinates - check that the right names come back and count matches
    @Test
    final void myranUnderlings() {
        List<String> list = new ArrayList<>();
        List<String> underlings = tl.getUnderlings("Myran", list);
        assertEquals(uMyran.size(), underlings.size());
        assertFalse(underlings.retainAll(uMyran));
    }

    @Test
    final void ravenUnderlings() {
        List<String> list = new LinkedList<>();
        List<String> underlings = tl.getUnderlings("Räven", list);
        assertEquals(uRaven.size(), underlings.size());
        assertFalse(underlings.retainAll(uRaven));
    }

    @Test
    final void skumtomtenUnderlings() {
        List<String> list = new LinkedList<>();
        List<String> underlings = tl.getUnderlings("Skumtomten", list);
        assertEquals(uSkumtomten.size(), underlings.size());
        assertFalse(underlings.retainAll(uSkumtomten));
    }

    @Test
    final void trotterUnderlings() {
        List<String> list = new LinkedList<>();
        List<String> underlings = tl.getUnderlings("Trötter", list);
        assertEquals(uTrotter.size(), underlings.size());
        assertFalse(underlings.retainAll(uTrotter));
    }

    @Test
    final void butterUnderlings() {
        List<String> list = new LinkedList<>();
        List<String> underlings = tl.getUnderlings("Butter", list);
        assertEquals(uButter.size(), underlings.size());
        assertFalse(underlings.retainAll(uButter));
    }

    @Test
    final void gladerUnderlings() {
        List<String> list = new LinkedList<>();
        List<String> underlings = tl.getUnderlings("Glader", list);
        assertEquals(uGlader.size(), underlings.size());
        assertFalse(underlings.retainAll(uGlader));
    }

    @Test
    final void tomtenUnderlings() {
        List<String> list = new LinkedList<>();
        List<String> underlings = tl.getUnderlings("Tomten", list);
        assertEquals(uTomten.size(), underlings.size());
        assertFalse(underlings.retainAll(uTomten));
    }
}
