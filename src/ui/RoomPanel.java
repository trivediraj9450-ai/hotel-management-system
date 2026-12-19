package ui;

import dao.RoomDAO;
import model.Room;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class RoomPanel extends JPanel {

    private DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"Room No", "Type", "Price", "Status"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    };
    private JTable table = new JTable(tableModel);

    private JTextField roomNoField = new JTextField(5);
    private JComboBox<String> typeBox =
            new JComboBox<>(new String[]{"Single", "Double", "Deluxe", "Suite"});
    private JTextField priceField = new JTextField(7);

    private RoomDAO dao = new RoomDAO();

    public RoomPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        form.add(new JLabel("Room No:"));
        form.add(roomNoField);
        form.add(new JLabel("Type:"));
        form.add(typeBox);
        form.add(new JLabel("Price:"));
        form.add(priceField);

        JButton addBtn = new JButton("Add Room");
        JButton refreshBtn = new JButton("Refresh");
        form.add(addBtn);
        form.add(refreshBtn);
        add(form, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> addRoom());
        refreshBtn.addActionListener(e -> loadRooms());

        loadRooms();
    }

    public void loadRooms() {
        tableModel.setRowCount(0);
        try {
            for (Room r : dao.getAllRooms()) {
                tableModel.addRow(new Object[]{
                        r.getRoomNo(), r.getRoomType(), r.getPrice(), r.getStatus()});
            }
        } catch (Exception ex) {
            showError("Could not load rooms: " + ex.getMessage());
        }
    }

    private void addRoom() {
        try {
            int roomNo = Integer.parseInt(roomNoField.getText().trim());
            double price = Double.parseDouble(priceField.getText().trim());
            String type = (String) typeBox.getSelectedItem();

            if (price <= 0) {
                showError("Price must be greater than 0");
                return;
            }

            dao.addRoom(new Room(roomNo, type, price, "AVAILABLE"));
            roomNoField.setText("");
            priceField.setText("");
            loadRooms();

        } catch (NumberFormatException ex) {
            showError("Room number and price must be numbers");
        } catch (java.sql.SQLIntegrityConstraintViolationException ex) {
            showError("That room number already exists");
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
