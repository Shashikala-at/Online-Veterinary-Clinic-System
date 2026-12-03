package vetclinic;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AddPetForm extends JFrame {
    // --- UI Components ---
    private JTextField nameField, typeField, breedField, colorField, ageField, weightField, ownerIdField;
    private JComboBox<String> genderBox, vaccinationBox;
    private JTextArea notesArea;
    private JButton addBtn;

    // --- Constructor ---
    public AddPetForm() {
        setTitle("Add Pet");
        getContentPane().setBackground(new Color(236, 240, 241));
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        Font labelFont = new Font("Arial", Font.BOLD, 14);

        // --- Name ---
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setFont(labelFont);
        nameField = new JTextField(15);

        // --- Type ---
        JLabel typeLabel = new JLabel("Type:");
        typeLabel.setFont(labelFont);
        typeField = new JTextField(15);

        // --- Breed ---
        JLabel breedLabel = new JLabel("Breed:");
        breedLabel.setFont(labelFont);
        breedField = new JTextField(15);

        // --- Gender ---
        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setFont(labelFont);
        genderBox = new JComboBox<>(new String[]{"Male", "Female"});

        // --- Color ---
        JLabel colorLabel = new JLabel("Color:");
        colorLabel.setFont(labelFont);
        colorField = new JTextField(15);

        // --- Age ---
        JLabel ageLabel = new JLabel("Age:");
        ageLabel.setFont(labelFont);
        ageField = new JTextField(15);

        // --- Weight ---
        JLabel weightLabel = new JLabel("Weight (kg):");
        weightLabel.setFont(labelFont);
        weightField = new JTextField(15);

        // --- Vaccination ---
        JLabel vaccinationLabel = new JLabel("Vaccination:");
        vaccinationLabel.setFont(labelFont);
        vaccinationBox = new JComboBox<>(new String[]{"Vaccinated", "Not Vaccinated"});

        // --- Medical Notes ---
        JLabel notesLabel = new JLabel("Medical Notes:");
        notesLabel.setFont(labelFont);
        notesArea = new JTextArea(3, 15);
        notesArea.setLineWrap(true);
        notesArea.setWrapStyleWord(true);
        JScrollPane notesScroll = new JScrollPane(notesArea);

        // --- Owner ID ---
        JLabel ownerLabel = new JLabel("Owner ID:");
        ownerLabel.setFont(labelFont);
        ownerIdField = new JTextField(15);

        // --- Button ---
        addBtn = new JButton("Add Pet");
        addBtn.setFont(new Font("Arial", Font.BOLD, 14));
        addBtn.setBackground(new Color(52, 152, 219));
        addBtn.setForeground(Color.WHITE);

        // --- Layout setup ---
        int y = 0;
        gbc.gridx = 0; gbc.gridy = y; add(nameLabel, gbc);
        gbc.gridx = 1; add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = ++y; add(typeLabel, gbc);
        gbc.gridx = 1; add(typeField, gbc);

        gbc.gridx = 0; gbc.gridy = ++y; add(breedLabel, gbc);
        gbc.gridx = 1; add(breedField, gbc);

        gbc.gridx = 0; gbc.gridy = ++y; add(genderLabel, gbc);
        gbc.gridx = 1; add(genderBox, gbc);

        gbc.gridx = 0; gbc.gridy = ++y; add(colorLabel, gbc);
        gbc.gridx = 1; add(colorField, gbc);

        gbc.gridx = 0; gbc.gridy = ++y; add(ageLabel, gbc);
        gbc.gridx = 1; add(ageField, gbc);

        gbc.gridx = 0; gbc.gridy = ++y; add(weightLabel, gbc);
        gbc.gridx = 1; add(weightField, gbc);

        gbc.gridx = 0; gbc.gridy = ++y; add(vaccinationLabel, gbc);
        gbc.gridx = 1; add(vaccinationBox, gbc);

        gbc.gridx = 0; gbc.gridy = ++y; add(notesLabel, gbc);
        gbc.gridx = 1; add(notesScroll, gbc);

        gbc.gridx = 0; gbc.gridy = ++y; add(ownerLabel, gbc);
        gbc.gridx = 1; add(ownerIdField, gbc);

        gbc.gridx = 0; gbc.gridy = ++y; gbc.gridwidth = 2;
        add(addBtn, gbc);

        // --- Button Action ---
        addBtn.addActionListener(e -> addPet());

        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    // --- Add Pet Method ---
    private void addPet() {
        try (Connection con = DBConnection.connect()) {
            // ✅ Read and trim input fields
            String name = nameField.getText().trim();
            String type = typeField.getText().trim();
            String breed = breedField.getText().trim();
            String gender = (String) genderBox.getSelectedItem();
            String color = colorField.getText().trim();
            String ageText = ageField.getText().trim();
            String weightText = weightField.getText().trim();
            String vaccination = (String) vaccinationBox.getSelectedItem();
            String medicalNotes = notesArea.getText().trim();
            String ownerIdText = ownerIdField.getText().trim();

            // ✅ Validate that numeric fields are not empty
            if (ageText.isEmpty() || weightText.isEmpty() || ownerIdText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "⚠️ Age, Weight, and Owner ID cannot be empty.");
                return;
            }

            // ✅ Convert to numeric types safely
            int age;
            double weight;
            int ownerId;
            try {
                age = Integer.parseInt(ageText);
                weight = Double.parseDouble(weightText);
                ownerId = Integer.parseInt(ownerIdText);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "⚠️ Please enter valid numbers for Age, Weight, and Owner ID.");
                return; // stop execution if invalid
            }

            // ✅ Prepare SQL insert
            String sql = "INSERT INTO pets (name, type, breed, gender, color, age, weight, vaccination_status, medical_notes, owner_id) "
                       + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, name);
            pst.setString(2, type);
            pst.setString(3, breed);
            pst.setString(4, gender);
            pst.setString(5, color);
            pst.setInt(6, age);
            pst.setDouble(7, weight);
            pst.setString(8, vaccination);
            pst.setString(9, medicalNotes);
            pst.setInt(10, ownerId);

            // ✅ Execute update
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "✅ Pet added successfully!");
            dispose();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "⚠️ Database Error: " + ex.getMessage());
        }
    }

    // --- Main method (for testing form alone) ---
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AddPetForm().setVisible(true));
    }
}
