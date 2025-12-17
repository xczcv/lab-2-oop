package lab2;

public class Lab2 {
    public static void main(String[] args) {
        int recordBookNumber = 4216;

        short[][] B = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        try {
            short[][] C = Lab2Ops.transpose(B);
            long result = Lab2Ops.sumOfRowMaximums(C);
            System.out.println("Record book number: " + recordBookNumber);
            System.out.println("Derived constants: C5=1, C7=2, C11=3");
            System.out.println("Matrix operation (C5=1): C = transpose(B)");
            System.out.println("Action with C (C11=3): sum of maximum elements in each row");
            System.out.println();

            System.out.println("Matrix B:");
            Lab2Ops.print(B);

            System.out.println("Matrix C = B^T:");
            Lab2Ops.print(C);

            System.out.println("Result = " + result);
        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
