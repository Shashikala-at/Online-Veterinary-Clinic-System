package vetclinic;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class RegisterForm extends JFrame {
    private JTextField usernameField, emailField, contactField, dobField, ageField, addressField;
    private JPasswordField passwordField;
    private JComboBox<String> roleBox, genderBox, securityQuestionBox;
    private JTextField securityAnswerField;
    private JButton registerBtn;

    public RegisterForm() {
        setTitle("Register User");

        // ✅ Background color
        getContentPane().setBackground(new Color(236, 240, 241));

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Arial", Font.BOLD, 16);

        // Username
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(labelFont);
        usernameField = new JTextField(15);

        // Password
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(labelFont);
        passwordField = new JPasswordField(15);

        // DOB
        JLabel dobLabel = new JLabel("Date of Birth (YYYY-MM-DD):");
        dobLabel.setFont(labelFont);
        dobField = new JTextField(15);

        // Age
        JLabel ageLabel = new JLabel("Age:");
        ageLabel.setFont(labelFont);
        ageField = new JTextField(15);

        // Gender
        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setFont(labelFont);
        genderBox = new JComboBox<>(new String[]{"Male", "Female", "Other"});

        // Contact
        JLabel contactLabel = new JLabel("Contact No:");
        contactLabel.setFont(labelFont);
        contactField = new JTextField(15);

        // Email
        JLabel emailLabel = new JLabel("Email ID:");
        emailLabel.setFont(labelFont);
        emailField = new JTextField(15);

        // Address
        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setFont(labelFont);
        addressField = new JTextField(15);

        // Security Question
        JLabel sqLabel = new JLabel("Security Question:");
        sqLabel.setFont(labelFont);
        securityQuestionBox = new JComboBox<>(new String[]{
                "What is your pet's name?",
                "What is your favorite color?",
                "What is your birth city?"
        });

        // Security Answer
        JLabel saLabel = new JLabel("Security Answer:");
        saLabel.setFont(labelFont);
        securityAnswerField = new JTextField(15);

        // Role
        JLabel roleLabel = new JLabel("Role:");
        roleLabel.setFont(labelFont);
        roleBox = new JComboBox<>(new String[]{"admin", "staff", "customer"});

        // Register Button
        registerBtn = new JButton("Register");
        registerBtn.setFont(new Font("Arial", Font.BOLD, 14));
        registerBtn.setBackground(new Color(39, 174, 96));
        registerBtn.setForeground(Color.WHITE);

        // 🔹 Add components in proper order
        int row = 0;

        gbc.gridx = 0; gbc.gridy = row; add(userLabel, gbc);
        gbc.gridx = 1; add(usernameField, gbc);

        gbc.gridx = 0; gbc.gridy = ++row; add(passLabel, gbc);
        gbc.gridx = 1; add(passwordField, gbc);

        gbc.gridx = 0; gbc.gridy = ++row; add(dobLabel, gbc);
        gbc.gridx = 1; add(dobField, gbc);

        gbc.gridx = 0; gbc.gridy = ++row; add(ageLabel, gbc);
        gbc.gridx = 1; add(ageField, gbc);

        gbc.gridx = 0; gbc.gridy = ++row; add(genderLabel, gbc);
        gbc.gridx = 1; add(genderBox, gbc);

        gbc.gridx = 0; gbc.gridy = ++row; add(contactLabel, gbc);
        gbc.gridx = 1; add(contactField, gbc);

        gbc.gridx = 0; gbc.gridy = ++row; add(emailLabel, gbc);
        gbc.gridx = 1; add(emailField, gbc);

        gbc.gridx = 0; gbc.gridy = ++row; add(addressLabel, gbc);
        gbc.gridx = 1; add(addressField, gbc);

        gbc.gridx = 0; gbc.gridy = ++row; add(sqLabel, gbc);
        gbc.gridx = 1; add(securityQuestionBox, gbc);

        gbc.gridx = 0; gbc.gridy = ++row; add(saLabel, gbc);
        gbc.gridx = 1; add(securityAnswerField, gbc);

        gbc.gridx = 0; gbc.gridy = ++row; add(roleLabel, gbc);
        gbc.gridx = 1; add(roleBox, gbc);

        gbc.gridx = 0; gbc.gridy = ++row; gbc.gridwidth = 2;
        add(registerBtn, gbc);

        // Button Action
        registerBtn.addActionListener(e -> registerUser());

        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void registerUser() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        String dob = dobField.getText();
        String age = ageField.getText();
        String gender = (String) genderBox.getSelectedItem();
        String contact = contactField.getText();
        String email = emailField.getText();
        String address = addressField.getText();
        String securityQuestion = (String) securityQuestionBox.getSelectedItem();
        String securityAnswer = securityAnswerField.getText();
        String role = (String) roleBox.getSelectedItem();

        try (Connection con = DBConnection.connect()) {
            // ✅ Make sure your 'users' table has these columns:
            // username, password, dob, age, gender, contact, email, address, security_question, security_answer, role
            String sql = "INSERT INTO users(username, password, dob, age, gender, contact, email, address, security_question, security_answer, role) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, username);
            pst.setString(2, password);
            pst.setString(3, dob);
            pst.setString(4, age);
            pst.setString(5, gender);
            pst.setString(6, contact);
            pst.setString(7, email);
            pst.setString(8, address);
            pst.setString(9, securityQuestion);
            pst.setString(10, securityAnswer);
            pst.setString(11, role);

            pst.executeUpdate();

            JLabel message = new JLabel("✅ User registered successfully!");
            message.setFont(new Font("Arial", Font.BOLD, 18));
            JOptionPane.showMessageDialog(this, message);

            dispose();
        } catch (SQLException ex) {
            JLabel message = new JLabel("⚠️ Error: " + ex.getMessage());
            message.setFont(new Font("Arial", Font.BOLD, 18));
            JOptionPane.showMessageDialog(this, message);
        }
    }
}
