package vetclinic;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AddInventoryForm extends JFrame {
    private JTextField nameField, quantityField, priceField;
    private JButton addBtn;

    public AddInventoryForm() {
        setTitle("Add Inventory Item");
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);

        Font labelFont = new Font("Arial", Font.BOLD, 14);

        JLabel nameLabel = new JLabel("Item Name:");
        nameLabel.setFont(labelFont);
        nameField = new JTextField(15);

        JLabel qtyLabel = new JLabel("Quantity:");
        qtyLabel.setFont(labelFont);
        quantityField = new JTextField(15);

        JLabel priceLabel = new JLabel("Price:");
        priceLabel.setFont(labelFont);
        priceField = new JTextField(15);

        addBtn = new JButton("Add Item");
        addBtn.setFont(new Font("Arial", Font.BOLD, 14));
        addBtn.setBackground(new Color(230, 126, 34));
        addBtn.setForeground(Color.WHITE);

        // Layout Setup
        gbc.gridx = 0; gbc.gridy = 0; add(nameLabel, gbc);
        gbc.gridx = 1; add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1; add(qtyLabel, gbc);
        gbc.gridx = 1; add(quantityField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; add(priceLabel, gbc);
        gbc.gridx = 1; add(priceField, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        add(addBtn, gbc);

        addBtn.addActionListener(e -> addInventoryItem());

        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void addInventoryItem() {
        String name = nameField.getText().trim();
        String qtyText = quantityField.getText().trim();
        String priceText = priceField.getText().trim();

        // Basic validation
        if (name.isEmpty() || qtyText.isEmpty() || priceText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Please fill in all fields!");
            return;
        }

        try (Connection con = DBConnection.connect()) {
            int quantity = Integer.parseInt(qtyText);
            double price = Double.parseDouble(priceText);

            String sql = "INSERT INTO inventory(name, quantity, price) VALUES (?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, name);
            pst.setInt(2, quantity);
            pst.setDouble(3, price);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "✅ Inventory item added successfully!");
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "⚠️ Quantity and Price must be numeric!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "⚠️ Database Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AddInventoryForm().setVisible(true));
    }
}
