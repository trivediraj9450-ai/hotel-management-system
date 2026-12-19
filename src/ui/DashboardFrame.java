package ui;

import javax.swing.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {
        setTitle("Hotel Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 500);
        setLocationRelativeTo(null);

        RoomPanel roomPanel = new RoomPanel();
        BookingPanel bookingPanel = new BookingPanel();
        BookingListPanel listPanel = new BookingListPanel();

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Rooms", roomPanel);
        tabs.addTab("New Booking", bookingPanel);
        tabs.addTab("Bookings", listPanel);

        tabs.addChangeListener(e -> {
            if (tabs.getSelectedComponent() == roomPanel) {
                roomPanel.loadRooms();
            } else if (tabs.getSelectedComponent() == bookingPanel) {
                bookingPanel.loadRooms();
            } else if (tabs.getSelectedComponent() == listPanel) {
                listPanel.loadBookings();
            }
        });

        add(tabs);
    }
}