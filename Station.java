public class Station {
    private String name;
    private int capacity;
    private Bike[] bikesList;
    private int bikeCount;
    
    public Station(String name, int capacity) {
        this.name = name;   
        this.capacity = capacity;
        bikesList = new Bike[capacity];
        bikeCount = 0;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getBikeCount() {
        return bikeCount;
    }

    /**
     * Adds a bike to this station, called by StationController.addBikeToStation() after checking if the station is full
     * @param newBikeId
     */
    public void addBike(String newBikeId) {
        if (!StationController.isStationFull(name)) {
            bikesList[bikeCount++] = new Bike(newBikeId);
            System.out.printf(StationController.BIKE_ADDED_MSG, name, newBikeId);
            if (StationController.bikeCountGlobal == StationController.bikeIdsRegisteredGlobal.length)
                StationController.growBikes();
            StationController.bikeIdsRegisteredGlobal[StationController.bikeCountGlobal++] = newBikeId;
        } else {
            System.out.printf(StationController.STATION_FULL_ERROR_MSG, name);
        }

    }
}