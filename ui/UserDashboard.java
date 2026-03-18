package ui;

import javax.swing.*;
import java.awt.*;
import util.FileUtil;
import java.util.List;

public class UserDashboard extends JFrame {

    public UserDashboard(String username) {
        setTitle("User Dashboard");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(new Color(230, 240, 255));

        JLabel welcome = new JLabel("Welcome, " + username);
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 18));
        welcome.setForeground(new Color(25, 118, 210));
        welcome.setBounds(140, 50, 250, 30);
        add(welcome);

        JButton backBtn = new JButton("⬅ Logout");
        backBtn.setBounds(20, 20, 110, 35);
        backBtn.setBackground(new Color(220, 53, 69));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        add(backBtn);

        backBtn.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        JButton buyBtn = new JButton("Buy Book ➡");
        buyBtn.setBounds(340, 20, 130, 35);
        buyBtn.setBackground(new Color(25, 118, 210));
        buyBtn.setForeground(Color.WHITE);
        buyBtn.setFocusPainted(false);
        buyBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        add(buyBtn);

        buyBtn.addActionListener(e -> {

            String productName = JOptionPane.showInputDialog(this, "Enter Book Name:");
            if (productName == null || productName.trim().isEmpty()) return;

            String qtyStr = JOptionPane.showInputDialog(this, "Enter Quantity:");
            if (qtyStr == null || qtyStr.trim().isEmpty()) return;

            int requestedQty;
            try {
                requestedQty = Integer.parseInt(qtyStr);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid quantity entered!");
                return;
            }

            List<String> products = FileUtil.readFile("data/products.txt");
            boolean found = false;

            for (String p : products) {
                String[] parts = p.split(",");

                if (parts.length >= 3) {
                    String name = parts[0].trim();
                    int price = Integer.parseInt(parts[1].trim());
                    int availableQty = Integer.parseInt(parts[2].trim());

                    if (name.equalsIgnoreCase(productName)) {
                        found = true;

                        // ✅ OUT OF STOCK CHECK
                        if (availableQty <= 0) {
                            JOptionPane.showMessageDialog(this, "This book is out of stock!");
                            return;
                        }

                        if (requestedQty > availableQty) {
                            JOptionPane.showMessageDialog(this, "Only " + availableQty + " books available!");
                            return;
                        }

                        // 💳 Payment Simulation
                        String cardNumber = JOptionPane.showInputDialog(this, "Enter Card Number:");
                        String cvv = JOptionPane.showInputDialog(this, "Enter CVV:");
                        String expiry = JOptionPane.showInputDialog(this, "Enter Expiry Date (MM/YY):");

                        int totalAmount = price * requestedQty;

                        JOptionPane.showMessageDialog(this,
                                "Payment Successful!\n\nBook: " + name +
                                "\nQuantity: " + requestedQty +
                                "\nTotal Bill: ₹" + totalAmount);

                        FileUtil.appendLine("data/orders.txt",
                                username + "," + name + "," + price + "," + requestedQty + "," + totalAmount);

                        FileUtil.updateQuantity("data/products.txt", name, availableQty - requestedQty);

                        return;
                    }
                }
            }

            if (!found) {
                JOptionPane.showMessageDialog(this, "This book is out of stock!");
            }
        });

        setVisible(true);
    }
}
