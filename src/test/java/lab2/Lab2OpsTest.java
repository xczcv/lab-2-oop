package lab2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Lab2OpsTest {

    @Test
    void transposeAndSumOfRowMaximums_matchVariantExample() {
        short[][] B = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        short[][] C = Lab2Ops.transpose(B);

        assertArrayEquals(new short[]{1, 4, 7}, C[0]);
        assertArrayEquals(new short[]{2, 5, 8}, C[1]);
        assertArrayEquals(new short[]{3, 6, 9}, C[2]);

        // C11=3: sum of max in each row => 7 + 8 + 9 = 24
        assertEquals(24L, Lab2Ops.sumOfRowMaximums(C));
    }

    @Test
    void nonRectangular_throws() {
        short[][] bad = new short[][]{
                new short[]{1, 2},
                new short[]{3}
        };
        assertThrows(IllegalArgumentException.class, () -> Lab2Ops.transpose(bad));
    }
}
