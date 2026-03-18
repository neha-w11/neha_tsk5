package ui;

import javax.swing.*;
import java.awt.*;
import util.FileUtil;
import java.util.List;

public class LoginFrame extends JFrame {

    private JTextField userField;
    private JPasswordField passField;
    private JComboBox<String> roleBox;

    public LoginFrame() {
        setTitle("Online Library Management System");
        setSize(420, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(232, 234, 246));

        JLabel title = new JLabel("Library Login", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(63, 81, 181));
        title.setBounds(100, 20, 220, 30);
        panel.add(title);

        JLabel roleLbl = new JLabel("Login As:");
        roleLbl.setBounds(50, 80, 100, 25);
        panel.add(roleLbl);

        roleBox = new JComboBox<>(new String[]{"User", "Admin"});
        roleBox.setBounds(160, 80, 160, 30);
        panel.add(roleBox);

        JLabel userLbl = new JLabel("Username:");
        userLbl.setBounds(50, 120, 100, 25);
        panel.add(userLbl);

        userField = new JTextField();
        userField.setBounds(160, 120, 160, 30);
        panel.add(userField);

        JLabel passLbl = new JLabel("Password:");
        passLbl.setBounds(50, 160, 100, 25);
        panel.add(passLbl);

        passField = new JPasswordField();
        passField.setBounds(160, 160, 160, 30);
        panel.add(passField);

        JButton loginBtn = new JButton("Login ➡");
        loginBtn.setBounds(140, 215, 140, 40);
        loginBtn.setBackground(new Color(63, 81, 181));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        panel.add(loginBtn);

        loginBtn.addActionListener(e -> login());

        add(panel);
        setVisible(true);
    }

    private void login() {

    String user = userField.getText().trim();
    String pass = new String(passField.getPassword()).trim();
    String role = roleBox.getSelectedItem().toString();

    // ✅ ADMIN LOGIN CHECK
    if (role.equals("Admin")) {

        if (user.equals("admin@library.com") && pass.equals("Admin@123")) {
            JOptionPane.showMessageDialog(this, "Admin Login Successful!");
            new AdminDashboard();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Admin Credentials!");
        }

        return;   // 🔴 VERY IMPORTANT (stops user logic from running)
    }

    // 👤 USER LOGIN LOGIC

    // 🚫 Check if user was deleted
    List<String> deletedUsers = FileUtil.readFile("data/deleted_users.txt");

    for (String d : deletedUsers) {
        if (d.equalsIgnoreCase(user)) {
            JOptionPane.showMessageDialog(this,
                    "Your account has been deleted by Admin.\nPlease contact Admin.");
            return;
        }
    }

    List<String> users = FileUtil.readFile("data/users.txt");

    boolean found = false;

    for (String u : users) {
        String[] data = u.split(",");
        if (data.length >= 2) {
            if (data[0].equals(user) && data[1].equals(pass)) {
                found = true;
                break;
            }
        }
    }

    if (found) {
        new UserDashboard(user);
        dispose();
    } else {
        // Register new user
        FileUtil.appendLine("data/users.txt", user + "," + pass);
        JOptionPane.showMessageDialog(this, "New User Registered!");
        new UserDashboard(user);
        dispose();
    }
}
}