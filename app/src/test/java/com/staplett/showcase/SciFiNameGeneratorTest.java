package com.staplett.showcase;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

public class SciFiNameGeneratorTest {
    @Test
    public void combinesInputsAndChangesNameOnRepeatedGeneration() {
        String[] values = {"John", "Smith", "Chicago", "Ivy Tech", "Dog", "Yoda"};
        assertEquals("JoSmi ChIvy from the planet DogYoda",
                SciFiNameGenerator.generate(values, 1));
        assertEquals("JoSmi-2 ChIvy from the planet DogYoda",
                SciFiNameGenerator.generate(values, 2));
        assertNotEquals(SciFiNameGenerator.generate(values, 2),
                SciFiNameGenerator.generate(values, 3));
        String[] minimum = {"😀A", "Lee", "LA", "MIT", "X", "Y"};
        assertEquals("😀ALee LAMIT from the planet XY",
                SciFiNameGenerator.generate(minimum, 1));
    }
}
