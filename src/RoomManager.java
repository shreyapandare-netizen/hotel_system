import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RoomManager {

    public List<Room> getAllRooms() {
        List<Room> rooms = new ArrayList<>();
        String sql = "SELECT * FROM rooms ORDER BY room_number";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                rooms.add(new Room(rs.getInt("room_id"), rs.getString("room_number"),
                    rs.getString("room_type"), rs.getDouble("price_per_night"), rs.getBoolean("is_available")));
            }
        } catch (SQLException e) { System.err.println("Error fetching rooms: " + e.getMessage()); }
        return rooms;
    }

    public List<Room> getAvailableRooms() {
        List<Room> rooms = new ArrayList<>();
        String sql = "SELECT * FROM rooms WHERE is_available = TRUE ORDER BY room_type, room_number";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                rooms.add(new Room(rs.getInt("room_id"), rs.getString("room_number"),
                    rs.getString("room_type"), rs.getDouble("price_per_night"), rs.getBoolean("is_available")));
            }
        } catch (SQLException e) { System.err.println("Error fetching available rooms: " + e.getMessage()); }
        return rooms;
    }

    public Room getRoomById(int roomId) {
        String sql = "SELECT * FROM rooms WHERE room_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, roomId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return new Room(rs.getInt("room_id"), rs.getString("room_number"),
                rs.getString("room_type"), rs.getDouble("price_per_night"), rs.getBoolean("is_available"));
        } catch (SQLException e) { System.err.println("Error fetching room: " + e.getMessage()); }
        return null;
    }

    public boolean setRoomAvailability(int roomId, boolean available) {
        String sql = "UPDATE rooms SET is_available = ? WHERE room_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBoolean(1, available);
            ps.setInt(2, roomId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { System.err.println("Error updating room: " + e.getMessage()); }
        return false;
    }

    public void printRoomsTable(List<Room> rooms) {
        if (rooms.isEmpty()) { System.out.println("  No rooms found."); return; }
        String line = "+-------+----------+----------+--------------+------------+";
        System.out.println(line);
        System.out.printf("| %-5s | %-8s | %-8s | %-12s | %-10s |%n", "ID","Room No","Type","Price/Night","Status");
        System.out.println(line);
        for (Room r : rooms) System.out.println(r);
        System.out.println(line);
    }
}
