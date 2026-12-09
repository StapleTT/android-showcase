package com.staplett.showcase;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class GuessNumberTest {
    @Test
    public void winAddsFivePointsPerRemainingStrike() {
        assertEquals(100, GuessNumberFragment.pointsForWin(10));
        assertEquals(80, GuessNumberFragment.pointsForWin(6));
        assertEquals(55, GuessNumberFragment.pointsForWin(1));
    }
}
