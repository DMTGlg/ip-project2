public class Computations {
    private static final double CENTS_IN_ONE_EUR = 100.0;
    private static final String DECIMAL_STRING_FORMAT = "%.2f";

    public static double convertCentsToEur(int cents) {
        return cents / CENTS_IN_ONE_EUR;
    }

    public static void PrintDoubleToString(double val){
        System.out.printf(DECIMAL_STRING_FORMAT, val);
    }

}
