public class Room {
    private int roomId;
    private String roomNumber;
    private String roomType;
    private double pricePerNight;
    private boolean isAvailable;

    public Room(int roomId, String roomNumber, String roomType, double pricePerNight, boolean isAvailable) {
        this.roomId        = roomId;
        this.roomNumber    = roomNumber;
        this.roomType      = roomType;
        this.pricePerNight = pricePerNight;
        this.isAvailable   = isAvailable;
    }

    public int    getRoomId()        { return roomId; }
    public String getRoomNumber()    { return roomNumber; }
    public String getRoomType()      { return roomType; }
    public double getPricePerNight() { return pricePerNight; }
    public boolean isAvailable()     { return isAvailable; }

    @Override
    public String toString() {
        return String.format("| %-5d | %-8s | %-8s | %-12.2f | %-10s |",
            roomId, roomNumber, roomType, pricePerNight, isAvailable ? "Available" : "Occupied");
    }
}
