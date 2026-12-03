public class AccountManager {
    /**
     * Constants
     */
    private final static String USER_EXIST_ERROR_MSG = "User %s already registered.\n";
    public final static String USER_CREATED_MSG = "User %s successfully registered with balance %.2f euros.\n";

    public static User[] usersList;
    public static int userCount;

    /**
     * Initialize the users list and count
     */
    public static void initUsers() {
        usersList = new User[Computations.DEFAULT_ARRAY_SIZE];
        userCount = 0;
    }

    /**
     * Checks if the user already exists by name
     * @param name
     */
    public static boolean isUserExists(String name) {
        for (int i = 0; i < userCount; i++) {
            if (usersList[i].getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Grows the users array when it reaches its capacity
     */
    private static void grow() {
        User[] newUserList = new User[Computations.DEFAULT_ARRAY_SIZE * 2];
        for (int i = 0; i < usersList.length; i++) {
            newUserList[i] = usersList[i];
        }
        usersList = newUserList;
    }

    /**
     * Creates a new user
     * @param newUserName
     * @param newUserBalance
     */
    public static void createUser(String newUserName, int newUserBalance) {
        if (isUserExists(newUserName)) {
            System.out.printf(USER_EXIST_ERROR_MSG, newUserName);
        } else {
            if (newUserBalance < 0) {
                newUserBalance = 0;
            }
            double balanceInEur = Computations.convertCentsToEur(newUserBalance);
            System.out.printf(USER_CREATED_MSG, newUserName, balanceInEur);
            if (userCount == usersList.length) {
                grow();
            }
            usersList[userCount++] = new User(newUserName, newUserBalance);
        }
    }
}
