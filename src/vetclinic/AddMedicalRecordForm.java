package vetclinic;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AddMedicalRecordForm extends JFrame {
    private JTextField petIdField, diagnosisField, treatmentField;
    private JButton addBtn;

    public AddMedicalRecordForm() {
        setTitle("Add Medical Record");
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);

        Font labelFont = new Font("Arial", Font.BOLD, 14);

        JLabel petLabel = new JLabel("Pet ID:");
        petLabel.setFont(labelFont);
        petIdField = new JTextField(15);

        JLabel diagLabel = new JLabel("Diagnosis:");
        diagLabel.setFont(labelFont);
        diagnosisField = new JTextField(15);

        JLabel treatLabel = new JLabel("Treatment:");
        treatLabel.setFont(labelFont);
        treatmentField = new JTextField(15);

        addBtn = new JButton("Add Record");
        addBtn.setFont(new Font("Arial", Font.BOLD, 14));
        addBtn.setBackground(new Color(155, 89, 182));
        addBtn.setForeground(Color.WHITE);

        gbc.gridx = 0; gbc.gridy = 0; add(petLabel, gbc);
        gbc.gridx = 1; add(petIdField, gbc);

        gbc.gridx = 0; gbc.gridy = 1; add(diagLabel, gbc);
        gbc.gridx = 1; add(diagnosisField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; add(treatLabel, gbc);
        gbc.gridx = 1; add(treatmentField, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        add(addBtn, gbc);

        addBtn.addActionListener(e -> addMedicalRecord());

        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void addMedicalRecord() {
        try (Connection con = DBConnection.connect()) {
            String sql = "INSERT INTO medical_records(pet_id, diagnosis, treatment) VALUES (?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, Integer.parseInt(petIdField.getText()));
            pst.setString(2, diagnosisField.getText());
            pst.setString(3, treatmentField.getText());
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "✅ Medical record added successfully!");
            dispose();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "⚠️ Error: " + ex.getMessage());
        }
    }
}
