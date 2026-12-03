package vetclinic;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ScheduleAppointmentForm extends JFrame {
    private JTextField petNameField, vetField, dateField, timeField;
    private JButton scheduleBtn;

    public ScheduleAppointmentForm() {
        setTitle("Schedule Appointment");
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);

        Font labelFont = new Font("Arial", Font.BOLD, 14);

        // Pet Name
        JLabel petLabel = new JLabel("Pet Name:");
        petLabel.setFont(labelFont);
        petNameField = new JTextField(15);

        // Vet Name
        JLabel vetLabel = new JLabel("Vet Name:");
        vetLabel.setFont(labelFont);
        vetField = new JTextField(15);

        // Date
        JLabel dateLabel = new JLabel("Date (YYYY-MM-DD):");
        dateLabel.setFont(labelFont);
        dateField = new JTextField(15);

        // Time
        JLabel timeLabel = new JLabel("Time (HH:MM:SS):");
        timeLabel.setFont(labelFont);
        timeField = new JTextField(15);

        // Button
        scheduleBtn = new JButton("Schedule");
        scheduleBtn.setFont(new Font("Arial", Font.BOLD, 14));
        scheduleBtn.setBackground(new Color(241, 196, 15));
        scheduleBtn.setForeground(Color.BLACK);

        // Layout
        gbc.gridx = 0; gbc.gridy = 0; add(petLabel, gbc);
        gbc.gridx = 1; add(petNameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1; add(vetLabel, gbc);
        gbc.gridx = 1; add(vetField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; add(dateLabel, gbc);
        gbc.gridx = 1; add(dateField, gbc);

        gbc.gridx = 0; gbc.gridy = 3; add(timeLabel, gbc);
        gbc.gridx = 1; add(timeField, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        add(scheduleBtn, gbc);

        // Button action
        scheduleBtn.addActionListener(e -> scheduleAppointment());

        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void scheduleAppointment() {
        try (Connection con = DBConnection.connect()) {
            String sql = "INSERT INTO appointments(pet_name, vet_name, date, time) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, petNameField.getText().trim());
            pst.setString(2, vetField.getText().trim());
            pst.setString(3, dateField.getText().trim());
            pst.setString(4, timeField.getText().trim());

            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "✅ Appointment scheduled successfully!");
            dispose();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "⚠️ Database Error: " + ex.getMessage());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "⚠️ Unexpected Error: " + ex.getMessage());
        }
    }
}
