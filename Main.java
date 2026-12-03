import java.util.Scanner;

public class Main {
    /**
     * Constants
     */
    private final static String EXIT_CMD = "exit";
    private final static String INSTALL_CMD = "install";
    private final static String ADD_CMD = "add";
    private final static String REGISTER_CMD = "register";
    private final static String PICKUP_CMD = "pickup";
    private final static String RETURN_CMD = "return";
    private final static String STATION_CMD = "station";
    private final static String PAY_CMD = "pay";
    private final static String TOP_CMD = "top";
    
    private final static String EXIT_MSG = "Application exited.\n";
    private final static String INVALID_CMD_MSG = "Invalid command.\n";

    private static void procExitCmd() {
        System.out.printf(EXIT_MSG);
    }

    /**
     * Processes install command
     * @param in
     */
    private static void procInstCmd(Scanner in) {
        String newStationName = in.next();
        int newStationCapacity = in.nextInt();
        StationController.createStation(newStationName, newStationCapacity);
    }

    /**
     * Processes add command
     * @param in
     */
    private static void procAddCmd(Scanner in) {
        String newBikeId = in.next();
        String stationName = in.next();
        StationController.addBikeToStation(newBikeId, stationName);
    }

    /**
     * Processes register command
     * @param in
     */
    private static void procRegCmd(Scanner in) {
        String newUserName = in.next();
        int newUserBalance = in.nextInt();
        AccountManager.createUser(newUserName, newUserBalance);
    }

    private static void procPickCmd() {

    }

    private static void procRetCmd() {

    }

    private static void procStatCmd() {

    }


    private static void procPayCmd() {

    }


    private static void procTopCmd() {

    }

    /**
     * Process invalid commands
     */
    private static void invalidCmd() {
        System.out.printf(INVALID_CMD_MSG);
    }

    /**
     * Processes commands from console
     * @param: in
     */
    private static void procCommands(Scanner in) {
        String cmd;
        do {
            cmd = in.next();
            switch(cmd) {
                case EXIT_CMD -> procExitCmd();
                case INSTALL_CMD -> procInstCmd(in);
                case ADD_CMD -> procAddCmd(in);
                case REGISTER_CMD -> procRegCmd(in);
                case PICKUP_CMD -> procPickCmd();
                case RETURN_CMD -> procRetCmd();
                case STATION_CMD -> procStatCmd();
                case PAY_CMD -> procPayCmd();
                case TOP_CMD -> procTopCmd();
                default -> invalidCmd();
            }
            in.nextLine();
        } while (!cmd.equals(EXIT_CMD));
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        StationController.initStations();
        AccountManager.initUsers();
        procCommands(in);
        in.close();
    }
}
