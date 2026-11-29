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

    public void AddBikeToStation() {

    }
}