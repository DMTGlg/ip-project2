public class Computations {
    private static final double CENTS_IN_ONE_EUR = 100.0;
    public static final int DEFAULT_ARRAY_SIZE = 100;
    public static final int ARRAY_GROWTH_FACTOR = 2;
    public static final int ARRAY_FIND_NOT_FOUND = -1;

    public static double convertCentsToEur(int cents) {
        return cents / CENTS_IN_ONE_EUR;
    }

}
