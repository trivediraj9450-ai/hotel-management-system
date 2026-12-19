

package ui;

import dao.BookingDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class BookingListPanel extends JPanel {

    private DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Guest", "Room", "Check-in", "Check-out", "Status", "Bill"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    };
    private JTable table = new JTable(tableModel);
    private BookingDAO dao = new BookingDAO();

    public BookingListPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton checkoutBtn = new JButton("Check Out Selected");
        JButton refreshBtn = new JButton("Refresh");
        buttons.add(checkoutBtn);
        buttons.add(refreshBtn);
        add(buttons, BorderLayout.SOUTH);

        checkoutBtn.addActionListener(e -> checkOutSelected());
        refreshBtn.addActionListener(e -> loadBookings());

        loadBookings();
    }

    public void loadBookings() {
        tableModel.setRowCount(0);
        try {
            for (Object[] row : dao.getAllBookings()) {
                tableModel.addRow(row);
            }
        } catch (Exception ex) {
            showError("Could not load bookings: " + ex.getMessage());
        }
    }

    private void checkOutSelected() {
        int row = table.getSelectedRow();
        if (row == -1) {
            showError("Please select a booking first");
            return;
        }

        String status = (String) tableModel.getValueAt(row, 5);
        if (!"BOOKED".equals(status)) {
            showError("This booking is already checked out");
            return;
        }

        int bookingId = (int) tableModel.getValueAt(row, 0);
        String guest = (String) tableModel.getValueAt(row, 1);

        int choice = JOptionPane.showConfirmDialog(this,
                "Check out " + guest + " (booking " + bookingId + ")?",
                "Confirm check-out", JOptionPane.YES_NO_OPTION);
        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            double bill = dao.checkOut(bookingId);
            if (bill < 0) {
                showError("No active booking found");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Check-out complete.\nTotal bill: Rs." + bill);
            }
            loadBookings();
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}