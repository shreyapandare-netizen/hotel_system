import java.sql.Date;

public class Reservation {
    private int reservationId;
    private int guestId;
    private int roomId;
    private String guestName;
    private String roomNumber;
    private Date checkInDate;
    private Date checkOutDate;
    private double totalAmount;
    private String status;

    public Reservation(int reservationId, int guestId, int roomId, String guestName,
                       String roomNumber, Date checkInDate, Date checkOutDate,
                       double totalAmount, String status) {
        this.reservationId = reservationId;
        this.guestId       = guestId;
        this.roomId        = roomId;
        this.guestName     = guestName;
        this.roomNumber    = roomNumber;
        this.checkInDate   = checkInDate;
        this.checkOutDate  = checkOutDate;
        this.totalAmount   = totalAmount;
        this.status        = status;
    }

    public int    getReservationId() { return reservationId; }
    public int    getGuestId()       { return guestId; }
    public int    getRoomId()        { return roomId; }
    public String getGuestName()     { return guestName; }
    public String getRoomNumber()    { return roomNumber; }
    public Date   getCheckInDate()   { return checkInDate; }
    public Date   getCheckOutDate()  { return checkOutDate; }
    public double getTotalAmount()   { return totalAmount; }
    public String getStatus()        { return status; }

    @Override
    public String toString() {
        return String.format("| %-5d | %-25s | %-8s | %-12s | %-12s | %-10.2f | %-12s |",
            reservationId, guestName, roomNumber,
            checkInDate.toString(),
            checkOutDate != null ? checkOutDate.toString() : "N/A",
            totalAmount, status);
    }
}
