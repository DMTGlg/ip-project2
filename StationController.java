public class StationController {
    /**
     * Constants
     */
    private final static String STATION_EXIST_ERROR_MSG = "Station %s already exists.\n";
    public final static String BIKE_EXIST_ERROR_MSG = "Bike %s already exists.\n";
    private final static String STATION_CREATION_ERROR_MSG = "Station %s cannot be created with %d docking stations.\n";
    private final static String STATION_INVALID_ERROR_MSG = "Station %s not found.\n";
    public final static String STATION_FULL_ERROR_MSG = "Station %s does not have available docks.\n";
    public final static String STATION_CREATED_MSG = "Station %s is available with %d docking stations.\n";
    public final static String BIKE_ADDED_MSG = "Station %s now has bike %s in one of its docking stations.\n";
    private final static int MIN_CAPACITY = 1;

    public static Station[] stationsList;
    public static int stationCount;

    public static String[] bikeIdsRegisteredGlobal;
    public static int bikeCountGlobal;

    /**
     * Initializes the stations list and count
     */
    public static void initStations() {
        stationsList = new Station[Computations.DEFAULT_ARRAY_SIZE];
        bikeIdsRegisteredGlobal = new String[Computations.DEFAULT_ARRAY_SIZE];
        stationCount = 0;
        bikeCountGlobal = 0;
    }

    /**
     * Grows the stations array when it reaches its capacity
     */
    private static void growStations() {
        Station[] newStationsList = new Station[Computations.DEFAULT_ARRAY_SIZE * Computations.ARRAY_GROWTH_FACTOR];
        for (int i = 0; i < stationsList.length; i++) {
            newStationsList[i] = stationsList[i];
        }
        stationsList = newStationsList;
    }

    /**
     * Grows the bikes array when it reaches its capacity
     */
    public static void growBikes() {
        String[] newBikeIdsList = new String[Computations.DEFAULT_ARRAY_SIZE * Computations.ARRAY_GROWTH_FACTOR];
        for (int i = 0; i < bikeIdsRegisteredGlobal.length; i++) {
            newBikeIdsList[i] = bikeIdsRegisteredGlobal[i];
        }
        bikeIdsRegisteredGlobal = newBikeIdsList;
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
            if (stationCount == stationsList.length) {
                growStations();
            }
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

    /**
     * Checks if the station is full
     * @param name
     */
    public static boolean isStationFull(String name) {
        int stationIndex = findStationIndex(name);
        if (stationIndex != Computations.ARRAY_FIND_NOT_FOUND) {
            return stationsList[stationIndex].getBikeCount() == stationsList[stationIndex].getCapacity();
        }
        return false;
    }

    /**
     * Finds the index of the station in the stations list
     * pre: name != null && stationCount >= 0
     * @param name
     */
    public static int findStationIndex(String name) {
        for (int i = 0; i < stationCount; i++) {
            if (stationsList[i].getName().equals(name)) {
                return i;
            }
        }
        return Computations.ARRAY_FIND_NOT_FOUND;
    }

    /**
     * Checks if the bike already exists
     * @param bikeId
     */
    public static boolean isBikeExists(String bikeId) {
        for (int i = 0; i < bikeCountGlobal; i++) {
            if (bikeIdsRegisteredGlobal[i].equals(bikeId)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Adds a bike to a station
     * @param newBikeId
     * @param stationName
     */
    public static void addBikeToStation(String newBikeId, String stationName) {
        if (isBikeExists(newBikeId)) {
            System.out.printf(BIKE_EXIST_ERROR_MSG, newBikeId);
        } else {
            int stationIndex = findStationIndex(stationName);
            if (stationIndex != Computations.ARRAY_FIND_NOT_FOUND) {
                stationsList[stationIndex].addBike(newBikeId);
            } else {
                System.out.printf(STATION_INVALID_ERROR_MSG, stationName);
            }
        }
    }
}
