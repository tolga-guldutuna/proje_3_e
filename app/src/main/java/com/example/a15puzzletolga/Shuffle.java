package com.example.a15puzzletolga;

import java.util.Random;

/** Creates random 4x4 boards that can be solved. 0 is the empty square. */
public class Shuffle {
    public static int[] tiles(Random random) {
        int[] num = new int[16];
        for (int i = 0; i < 16; i++)
            num[i] = i;
        for (int i = 15; i > 0; i--)
            swap(num, i, random.nextInt(i));

        if (!isSolvable(num)) {
            // Swapping two numbered tiles flips the parity. The empty square must stay where it is.
            int first = num[0] == 0 ? 1 : 0;
            int second = num[first + 1] == 0 ? first + 2 : first + 1;
            swap(num, first, second);
        }
        return num;
    }

    /** The empty square ends in the last row, so inversions plus its row must be odd. */
    static boolean isSolvable(int[] num) {
        int sum = 0;
        for (int i = 0; i < 16; i++) {
            if (num[i] == 0) {
                sum += i / 4;
                continue;
            }
            for (int j = i + 1; j < 16; j++)
                if (num[j] != 0 && num[j] < num[i])
                    sum++;
        }
        return sum % 2 == 1;
    }

    private static void swap(int[] num, int a, int b) {
        int t = num[a];
        num[a] = num[b];
        num[b] = t;
    }
}
