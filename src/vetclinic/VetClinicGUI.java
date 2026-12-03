package vetclinic;

import javax.swing.*;
import java.awt.*;

public class VetClinicGUI {
    public static void main(String[] args) {
        JFrame frame = new JFrame("🐾 Veterinary Clinic System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(15, 15));

        // Title
        JLabel title = new JLabel("🐾 Veterinary Clinic System", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

        // Buttons panel
        JPanel panel = new JPanel(new GridLayout(3, 2, 15, 15));
        JButton registerBtn = new JButton("Register");
        JButton loginBtn = new JButton("Login");
        JButton addPetBtn = new JButton("Add Pet");
        JButton scheduleBtn = new JButton("Schedule Appointment");
        JButton medicalBtn = new JButton("Add Medical Record");
        JButton inventoryBtn = new JButton("Add Inventory Item");

        JButton[] buttons = {registerBtn, loginBtn, addPetBtn, scheduleBtn, medicalBtn, inventoryBtn};
        for (JButton btn : buttons) {
            btn.setFont(new Font("Arial", Font.BOLD, 14));
            btn.setBackground(new Color(52, 152, 219));
            btn.setForeground(Color.WHITE);
            panel.add(btn);
        }

        // Exit button
        JButton exitBtn = new JButton("Exit");
        exitBtn.setFont(new Font("Arial", Font.BOLD, 14));
        exitBtn.setBackground(new Color(231, 76, 60));
        exitBtn.setForeground(Color.WHITE);

        // Add components
        frame.add(title, BorderLayout.NORTH);
        frame.add(panel, BorderLayout.CENTER);
        frame.add(exitBtn, BorderLayout.SOUTH);

        // Open Forms
        registerBtn.addActionListener(e -> new RegisterForm().setVisible(true));
        loginBtn.addActionListener(e -> new LoginForm().setVisible(true));
        addPetBtn.addActionListener(e -> new AddPetForm().setVisible(true));
        scheduleBtn.addActionListener(e -> new ScheduleAppointmentForm().setVisible(true));
        medicalBtn.addActionListener(e -> new AddMedicalRecordForm().setVisible(true));
        inventoryBtn.addActionListener(e -> new AddInventoryForm().setVisible(true));

        // ✅ Exit button with friendly message
        exitBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                frame,
                "🐾 Thank you for visiting our Veterinary Clinic!\n" +
                "We hope to see you and your lovely pets again soon. 🐶🐱",
                "Goodbye!",
                JOptionPane.INFORMATION_MESSAGE
            );
            System.exit(0);
        });

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
