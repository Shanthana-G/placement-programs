
class Bitwise {

    // a) Swap two numbers using XOR
    static void swap(int a, int b) {
        System.out.println("Before Swap: a = " + a + ", b = " + b);

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After Swap: a = " + a + ", b = " + b);
    }

    // b) Check power of two
    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    // c) Count set bits
    static int countSetBits(int n) {
        int count = 0;

        while (n != 0) {
            n = n & (n - 1);
            count++;
        }

        return count;
    }

    // d) Check odd number
    static boolean isOdd(int n) {
        return (n & 1) == 1;
    }

    // e) Multiply by 8
    static int multiplyBy8(int n) {
        return n << 3;
    }

    // Divide by 4
    static int divideBy4(int n) {
        return n >> 2;
    }

    public static void main(String[] args) {

        // Swap
        swap(10, 20);

        // Five test values
        int[] values = {2, 4, 7, 8, 16};

        System.out.println("\nPower of Two and Set Bits:");

        for (int n : values) {
            System.out.println("Number: " + n);
            System.out.println("Power of Two: " + isPowerOfTwo(n));
            System.out.println("Set Bits: " + countSetBits(n));
            System.out.println("Odd: " + isOdd(n));
            System.out.println();
        }

        // Shift operations
        System.out.println("Multiply 5 by 8: " + multiplyBy8(5));
        System.out.println("Divide 20 by 4: " + divideBy4(20));

        // Difference between >> and >>>
        int n = -16;

        System.out.println("\nRight Shift (>>): " + (n >> 2));
        System.out.println("Unsigned Right Shift (>>>): " + (n >>> 2));
    }
}
