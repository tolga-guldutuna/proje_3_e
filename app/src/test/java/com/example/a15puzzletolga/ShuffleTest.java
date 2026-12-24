package com.example.a15puzzletolga;

import org.junit.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class ShuffleTest {
    private static final int[] SOLVED = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 0};

    @Test
    public void everyShuffleHasAllTilesAndCanBeSolved() {
        for (int seed = 0; seed < 20000; seed++) {
            int[] tiles = Shuffle.tiles(new Random(seed));
            assertTrue("seed " + seed, Shuffle.isSolvable(tiles));
            Arrays.sort(tiles);
            for (int i = 0; i < 16; i++) assertEquals(i, tiles[i]);
        }
    }

    @Test
    public void swappingTwoTilesOfTheSolvedBoardIsUnsolvable() {
        int[] tiles = SOLVED.clone();
        tiles[13] = 15;
        tiles[14] = 14;
        assertTrue(Shuffle.isSolvable(SOLVED));
        assertFalse(Shuffle.isSolvable(tiles));
    }

    @Test
    public void legalMovesKeepTheBoardSolvable() {
        int[] tiles = SOLVED.clone();
        Random random = new Random(1);
        int empty = 15;
        for (int move = 0; move < 5000; move++) {
            int[] steps = {-4, 4, -1, 1};
            int next = empty + steps[random.nextInt(4)];
            boolean sameRow = next / 4 == empty / 4;
            boolean sameColumn = Math.abs(next - empty) == 4;
            if (next < 0 || next > 15 || !(sameRow || sameColumn)) continue;
            tiles[empty] = tiles[next];
            tiles[next] = 0;
            empty = next;
            assertTrue(Shuffle.isSolvable(tiles));
        }
    }
}
