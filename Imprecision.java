/**
 * Demonstrates floating-point imprecision using very large doubles.
 * Uses x = 12345.6789e200, y = 1/x, z = x*y and prints (1 - z).
 *
 * @author Alessandro Greco Munoz
 * @version v1.0
 * @since 2025-09-04
 */
public class Imprecision {
    public static void main(String[] args) {
        double x = 12345.6789e200, y, z;

        y = 1 / x;     // very small
        z = x * y;     // mathematically 1, but floating-point can be imprecise

        System.out.println("The value of x is: " + x);
        System.out.println("The value of y is: " + y);
        System.out.println("The value of z is: " + z);
        System.out.println("The value of (1 - z) is: " + (1 - z));
    }
}
