public class StationController {
    /**
     * Constants
     */
    private final static String STATION_EXIST_ERROR_MSG = "Station %s already exists.\n";
    private final static String STATION_CREATION_ERROR_MSG = "Station %s cannot be created with %d docking stations.\n";
    private final static String STATION_CREATED_MSG = "Station %s is available with %d docking stations.\n";
    private final static int MIN_CAPACITY = 1;

    private final static int DEFAULT_STATIONS = 100;

    public static Station[] stationsList;
    public static int stationCount;

    /**
     * Initializes the stations list and count
     */
    public static void initStations() {
        stationsList = new Station[DEFAULT_STATIONS];
        stationCount = 0;
    }

    /**
     * Creates a new station
     * @param newStationName
     * @param newStationCapacity
     */
    public static void createStation(String newStationName, int newStationCapacity) {
        if (isStationExists(newStationName)) {
            System.out.printf(STATION_EXIST_ERROR_MSG, newStationName);
        } else if (stationHasNotEnoughCapacity(newStationCapacity)) {
            System.out.printf(STATION_CREATION_ERROR_MSG, newStationName, newStationCapacity);
        }
        else {
            System.out.printf(STATION_CREATED_MSG, newStationName, newStationCapacity);
            stationsList[stationCount++] = new Station(newStationName, newStationCapacity);
        }
    }

    /**
     * Checks if the station already exists
     * pre: name != null && stationCount >= 0
     * @param name
     */
    public static boolean isStationExists(String name) {
        for (int i = 0; i < stationCount; i++) {
            if (stationsList[i].getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if the station doesnt have enough capacity
     * pre: capacity >= 1
     * @param capacity
     */
    public static boolean stationHasNotEnoughCapacity(int capacity) {
        return capacity < MIN_CAPACITY;
    }
}
