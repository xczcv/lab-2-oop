package lab2;

public final class Lab2Ops {

    private Lab2Ops() {}

    public static short[][] transpose(short[][] m) {
        requireRectangular(m);

        int rows = m.length;
        int cols = m[0].length;

        short[][] t = new short[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                t[j][i] = m[i][j];
            }
        }
        return t;
    }

    public static long sumOfRowMaximums(short[][] m) {
        requireRectangular(m);

        long sum = 0;
        for (int i = 0; i < m.length; i++) {
            short max = m[i][0];
            for (int j = 1; j < m[i].length; j++) {
                if (m[i][j] > max) max = m[i][j];
            }
            sum += max;
        }
        return sum;
    }

    public static void print(short[][] m) {
        requireRectangular(m);
        for (short[] row : m) {
            for (short v : row) {
                System.out.printf("%6d", (int) v);
            }
            System.out.println();
        }
    }

    private static void requireRectangular(short[][] m) {
        if (m == null) throw new IllegalArgumentException("Matrix is null");
        if (m.length == 0) throw new IllegalArgumentException("Matrix has 0 rows");
        if (m[0] == null || m[0].length == 0) throw new IllegalArgumentException("Matrix has 0 columns");

        int cols = m[0].length;
        for (int i = 0; i < m.length; i++) {
            if (m[i] == null) throw new IllegalArgumentException("Row " + i + " is null");
            if (m[i].length != cols) throw new IllegalArgumentException("Matrix is not rectangular");
        }
    }
}
