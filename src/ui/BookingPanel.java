package ui;

import dao.BookingDAO;
import dao.GuestDAO;
import dao.RoomDAO;
import model.Booking;
import model.Guest;
import model.Room;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;

public class BookingPanel extends JPanel {

    private JTextField nameField = new JTextField(15);
    private JTextField phoneField = new JTextField(15);
    private JTextField idField = new JTextField(15);
    private JComboBox<Room> roomBox = new JComboBox<>();
    private JTextField checkInField = new JTextField(10);
    private JTextField checkOutField = new JTextField(10);

    private RoomDAO roomDAO = new RoomDAO();

    public BookingPanel() {
        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));

        JPanel form = new JPanel(new GridLayout(7, 2, 10, 10));
        form.setBorder(BorderFactory.createTitledBorder("Guest and booking details"));

        form.add(new JLabel("Guest name:"));
        form.add(nameField);
        form.add(new JLabel("Phone (10 digits):"));
        form.add(phoneField);
        form.add(new JLabel("ID proof:"));
        form.add(idField);
        form.add(new JLabel("Room:"));
        form.add(roomBox);
        form.add(new JLabel("Check-in (yyyy-MM-dd):"));
        form.add(checkInField);
        form.add(new JLabel("Check-out (yyyy-MM-dd):"));
        form.add(checkOutField);

        form.add(new JLabel(""));
        JButton bookBtn = new JButton("Book Room");
        form.add(bookBtn);

        add(form);

        checkInField.setText(LocalDate.now().toString());
        checkOutField.setText(LocalDate.now().plusDays(1).toString());

        bookBtn.addActionListener(e -> bookNow());

        loadRooms();
    }

    public void loadRooms() {
        roomBox.removeAllItems();
        try {
            for (Room r : roomDAO.getAvailableRooms()) {
                roomBox.addItem(r);
            }
        } catch (Exception ex) {
            showError("Could not load rooms: " + ex.getMessage());
        }
    }

    private void bookNow() {
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String idProof = idField.getText().trim();
        Room room = (Room) roomBox.getSelectedItem();

        if (name.isEmpty()) {
            showError("Please enter the guest name");
            return;
        }
        if (!phone.matches("\\d{10}")) {
            showError("Phone number must be exactly 10 digits");
            return;
        }
        if (room == null) {
            showError("No room is available right now");
            return;
        }

        try {
            LocalDate checkIn = LocalDate.parse(checkInField.getText().trim());
            LocalDate checkOut = LocalDate.parse(checkOutField.getText().trim());

            if (checkIn.isBefore(LocalDate.now())) {
                showError("Check-in cannot be in the past");
                return;
            }
            if (!checkOut.isAfter(checkIn)) {
                showError("Check-out must be after check-in");
                return;
            }

            int guestId = new GuestDAO().addGuest(new Guest(name, phone, idProof));
            boolean ok = new BookingDAO().bookRoom(
                    new Booking(room.getRoomNo(), guestId, checkIn, checkOut));

            if (ok) {
                long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
                JOptionPane.showMessageDialog(this,
                        "Room " + room.getRoomNo() + " booked for " + nights + " night(s).\n"
                        + "Estimated bill: Rs." + (nights * room.getPrice()));
                nameField.setText("");
                phoneField.setText("");
                idField.setText("");
                loadRooms();
            } else {
                showError("Sorry, that room was just taken");
                loadRooms();
            }

        } catch (DateTimeParseException ex) {
            showError("Dates must look like 2026-12-20");
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}