import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservationManager {
    private RoomManager roomManager = new RoomManager();

    public int addGuest(String name, String email, String phone, String idProof) {
        String sql = "INSERT INTO guests (full_name, email, phone, id_proof) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, name);
            ps.setString(2, email.isEmpty() ? null : email);
            ps.setString(3, phone.isEmpty() ? null : phone);
            ps.setString(4, idProof.isEmpty() ? null : idProof);
            ps.executeUpdate();
            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) return keys.getInt(1);
        } catch (SQLException e) { System.err.println("Error adding guest: " + e.getMessage()); }
        return -1;
    }

    public boolean checkIn(int guestId, int roomId, Date checkInDate) {
        Room room = roomManager.getRoomById(roomId);
        if (room == null) { System.out.println("Room not found."); return false; }
        if (!room.isAvailable()) { System.out.println("Room is not available!"); return false; }
        String sql = "INSERT INTO reservations (guest_id, room_id, check_in_date, total_amount, status) VALUES (?, ?, ?, 0, 'ACTIVE')";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, guestId); ps.setInt(2, roomId); ps.setDate(3, checkInDate);
            ps.executeUpdate();
            roomManager.setRoomAvailability(roomId, false);
            return true;
        } catch (SQLException e) { System.err.println("Error during check-in: " + e.getMessage()); }
        return false;
    }

    public boolean checkOut(int reservationId, Date checkOutDate) {
        String fetchSql = "SELECT res.room_id, res.check_in_date, rm.price_per_night " +
            "FROM reservations res JOIN rooms rm ON res.room_id = rm.room_id " +
            "WHERE res.reservation_id = ? AND res.status = 'ACTIVE'";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(fetchSql)) {
            ps.setInt(1, reservationId);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) { System.out.println("No active reservation found with ID: " + reservationId); return false; }
            int roomId = rs.getInt("room_id");
            Date checkIn = rs.getDate("check_in_date");
            double pricePerNight = rs.getDouble("price_per_night");
            long nights = Math.max(1, (checkOutDate.getTime() - checkIn.getTime()) / (1000*60*60*24));
            double total = nights * pricePerNight;
            String upd = "UPDATE reservations SET check_out_date=?, total_amount=?, status='CHECKED_OUT' WHERE reservation_id=?";
            try (PreparedStatement ps2 = conn.prepareStatement(upd)) {
                ps2.setDate(1, checkOutDate); ps2.setDouble(2, total); ps2.setInt(3, reservationId);
                ps2.executeUpdate();
            }
            roomManager.setRoomAvailability(roomId, true);
            System.out.printf("%n  Bill Summary:%n  Nights: %d  |  Rate: INR %.2f/night  |  Total: INR %.2f%n", nights, pricePerNight, total);
            return true;
        } catch (SQLException e) { System.err.println("Error during check-out: " + e.getMessage()); }
        return false;
    }

    public List<Reservation> getActiveReservations() { return getReservations("WHERE res.status = 'ACTIVE'"); }
    public List<Reservation> getAllReservations()     { return getReservations(""); }

    private List<Reservation> getReservations(String where) {
        List<Reservation> list = new ArrayList<>();
        String sql = "SELECT res.*, g.full_name, rm.room_number FROM reservations res " +
            "JOIN guests g ON res.guest_id=g.guest_id JOIN rooms rm ON res.room_id=rm.room_id " +
            where + " ORDER BY res.created_at DESC";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Reservation(rs.getInt("reservation_id"), rs.getInt("guest_id"),
                    rs.getInt("room_id"), rs.getString("full_name"), rs.getString("room_number"),
                    rs.getDate("check_in_date"), rs.getDate("check_out_date"),
                    rs.getDouble("total_amount"), rs.getString("status")));
            }
        } catch (SQLException e) { System.err.println("Error fetching reservations: " + e.getMessage()); }
        return list;
    }

    public void printReservationsTable(List<Reservation> list) {
        if (list.isEmpty()) { System.out.println("  No reservations found."); return; }
        String line = "+-------+---------------------------+----------+--------------+--------------+------------+--------------+";
        System.out.println(line);
        System.out.printf("| %-5s | %-25s | %-8s | %-12s | %-12s | %-10s | %-12s |%n",
            "ID","Guest Name","Room","Check-In","Check-Out","Amount","Status");
        System.out.println(line);
        for (Reservation r : list) System.out.println(r);
        System.out.println(line);
    }
}
