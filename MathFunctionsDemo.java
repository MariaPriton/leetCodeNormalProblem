public class MathFunctionsDemo {
    public static void main(String[] args) {
        // 🔢 Arithmetic & Utility
        System.out.println("abs(-10) = " + Math.abs(-10));
        System.out.println("abs(10) = " + Math.abs(10));
        // Absolute value: -10 becomes 10

        System.out.println("addExact(1000000000, 1000000000) = " + Math.addExact(1000000000, 1000000000));
        // Adds two ints with overflow check. If overflow occurs, ArithmeticException is thrown.

        System.out.println("subtractExact(10, 5) = " + Math.subtractExact(10, 5));
        // Subtracts 5 from 10 → 5

        System.out.println("multiplyExact(20, 30) = " + Math.multiplyExact(20, 30));
        // Multiplies 20 * 30 → 600

        System.out.println("negateExact(15) = " + Math.negateExact(15));
        // Negates 15 → -15

        System.out.println("floorDiv(7, 3) = " + Math.floorDiv(7, 3));
        // Integer division rounded toward -∞ → 2

        System.out.println("floorDiv(-7, 3) = " + Math.floorDiv(-7, 3));
        // -7/3 = -2.333, rounds down to -3

        System.out.println("floorMod(7, 3) = " + Math.floorMod(7, 3));
        // Remainder consistent with floorDiv → 1

        System.out.println("floorMod(-7, 3) = " + Math.floorMod(-7, 3));
        // -7/3 = -3 remainder 2 → result = 2

        System.out.println("max(5, 9) = " + Math.max(5, 9));
        // Larger of 5 and 9 → 9

        System.out.println("min(5, 9) = " + Math.min(5, 9));
        // Smaller of 5 and 9 → 5

        System.out.println("signum(-15.0) = " + Math.signum(-15.0));
        // Returns -1.0 because number is negative

        System.out.println("copySign(2.5, -3.0) = " + Math.copySign(2.5, -3.0));
        // Takes magnitude of 2.5 but sign of -3.0 → -2.5


        // 📐 Rounding & Conversion
        System.out.println("ceil(4.3) = " + Math.ceil(4.3));
        // Rounds up → 5.0

        System.out.println("floor(4.7) = " + Math.floor(4.7));
        // Rounds down → 4.0

        System.out.println("round(4.5) = " + Math.round(4.5));
        // Rounds to nearest int → 5

        System.out.println("rint(4.5) = " + Math.rint(4.5));
        // Rounds to nearest int as double, ties to even → 4.0

        System.out.println("toDegrees(Math.PI) = " + Math.toDegrees(Math.PI));
        // Converts π radians to degrees → 180.0

        System.out.println("toRadians(180) = " + Math.toRadians(180));
        // Converts 180 degrees to radians → 3.14159...


        // 🧮 Exponential & Logarithmic
        System.out.println("exp(1) = " + Math.exp(1));
        // e^1 = 2.718...

        System.out.println("expm1(1) = " + Math.expm1(1));
        // e^1 - 1 = 1.718...

        System.out.println("log(10) = " + Math.log(10));
        // Natural log ln(10) ≈ 2.302

        System.out.println("log10(100) = " + Math.log10(100));
        // log base 10 of 100 = 2.0

        System.out.println("log1p(9) = " + Math.log1p(9));
        // ln(9+1) = ln(10) ≈ 2.302


        // 🔺 Power & Roots
        System.out.println("pow(2, 3) = " + Math.pow(2, 3));
        // 2^3 = 8.0

        System.out.println("sqrt(16) = " + Math.sqrt(16));
        // Square root of 16 = 4.0

        System.out.println("cbrt(27) = " + Math.cbrt(27));
        // Cube root of 27 = 3.0

        System.out.println("hypot(3, 4) = " + Math.hypot(3, 4));
        // √(3² + 4²) = 5.0


        // 🔄 Trigonometric Functions
        System.out.println("sin(Math.PI/2) = " + Math.sin(Math.PI/2));
        // sin(90°) = 1.0

        System.out.println("cos(0) = " + Math.cos(0));
        // cos(0°) = 1.0

        System.out.println("tan(Math.PI/4) = " + Math.tan(Math.PI/4));
        // tan(45°) = 1.0

        System.out.println("asin(1) = " + Math.asin(1));
        // arcsin(1) = π/2 radians

        System.out.println("acos(0) = " + Math.acos(0));
        // arccos(0) = π/2 radians

        System.out.println("atan(1) = " + Math.atan(1));
        // arctan(1) = π/4 radians

        System.out.println("atan2(1, 1) = " + Math.atan2(1, 1));
        // arctan(y/x) considering quadrant → π/4


        // 🌐 Hyperbolic Functions
        System.out.println("sinh(1) = " + Math.sinh(1));
        // Hyperbolic sine of 1 ≈ 1.175

        System.out.println("cosh(1) = " + Math.cosh(1));
        // Hyperbolic cosine of 1 ≈ 1.543

        System.out.println("tanh(1) = " + Math.tanh(1));
        // Hyperbolic tangent of 1 ≈ 0.761


        // 🎲 Random & Special
        System.out.println("random() = " + Math.random());
        // Random double between 0.0 and 1.0

        System.out.println("nextDown(1.0) = " + Math.nextDown(1.0));
        // Next representable double below 1.0

        System.out.println("nextUp(1.0) = " + Math.nextUp(1.0));
        // Next representable double above 1.0

        System.out.println("scalb(2.0, 3) = " + Math.scalb(2.0, 3));
        // 2.0 × 2^3 = 16.0

        System.out.println("ulp(1.0) = " + Math.ulp(1.0));
        // Unit in last place at 1.0 ≈ 2.22e-16


        // 📌 Constants
        System.out.println("Math.PI = " + Math.PI);
        // π constant = 3.14159...

        System.out.println("Math.E = " + Math.E);
        // Euler’s number = 2.71828...
    }
}
