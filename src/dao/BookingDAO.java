package dao;

import db.DBConnection;
import model.Booking;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class BookingDAO {

    public boolean bookRoom(Booking booking) throws SQLException {
        if (!booking.getCheckOut().isAfter(booking.getCheckIn())) {
            throw new IllegalArgumentException("Check-out must be after check-in");
        }

        String updateRoom = "UPDATE rooms SET status = 'BOOKED' "
                          + "WHERE room_no = ? AND status = 'AVAILABLE'";
        String insertBooking = "INSERT INTO bookings (room_no, guest_id, check_in, check_out) "
                             + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            try (PreparedStatement upd = con.prepareStatement(updateRoom);
                 PreparedStatement ins = con.prepareStatement(insertBooking)) {

                upd.setInt(1, booking.getRoomNo());
                if (upd.executeUpdate() == 0) {
                    con.rollback();
                    return false;
                }

                ins.setInt(1, booking.getRoomNo());
                ins.setInt(2, booking.getGuestId());
                ins.setDate(3, Date.valueOf(booking.getCheckIn()));
                ins.setDate(4, Date.valueOf(booking.getCheckOut()));
                ins.executeUpdate();

                con.commit();
                return true;

            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }
        public double checkOut(int bookingId) throws SQLException {
        String find = "SELECT b.room_no, b.check_in, b.check_out, r.price "
                    + "FROM bookings b JOIN rooms r ON b.room_no = r.room_no "
                    + "WHERE b.booking_id = ? AND b.status = 'BOOKED'";
        String closeBooking = "UPDATE bookings SET status = 'CHECKED_OUT', total_amount = ? "
                            + "WHERE booking_id = ?";
        String freeRoom = "UPDATE rooms SET status = 'AVAILABLE' WHERE room_no = ?";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            try (PreparedStatement findPs = con.prepareStatement(find);
                 PreparedStatement closePs = con.prepareStatement(closeBooking);
                 PreparedStatement freePs = con.prepareStatement(freeRoom)) {

                findPs.setInt(1, bookingId);
                ResultSet rs = findPs.executeQuery();

                if (!rs.next()) {
                    return -1;   // no active booking with this id
                }

                int roomNo = rs.getInt("room_no");
                LocalDate checkIn = rs.getDate("check_in").toLocalDate();
                LocalDate checkOut = rs.getDate("check_out").toLocalDate();
                double price = rs.getDouble("price");

                long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
                double total = nights * price;

                closePs.setDouble(1, total);
                closePs.setInt(2, bookingId);
                closePs.executeUpdate();

                freePs.setInt(1, roomNo);
                freePs.executeUpdate();

                con.commit();
                return total;

            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }
        public List<Object[]> getAllBookings() throws SQLException {
        List<Object[]> rows = new ArrayList<>();
        String sql = "SELECT b.booking_id, g.name, b.room_no, b.check_in, b.check_out, "
                   + "b.status, b.total_amount "
                   + "FROM bookings b JOIN guests g ON b.guest_id = g.guest_id "
                   + "ORDER BY b.booking_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                rows.add(new Object[]{
                        rs.getInt("booking_id"),
                        rs.getString("name"),
                        rs.getInt("room_no"),
                        rs.getDate("check_in"),
                        rs.getDate("check_out"),
                        rs.getString("status"),
                        rs.getDouble("total_amount")});
            }
        }
        return rows;
    }
}