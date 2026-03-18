package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import util.FileUtil;

public class AdminDashboard extends JFrame {

    public AdminDashboard() {

        setTitle("Admin Dashboard");
        setSize(750, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(new Color(243, 232, 255));

        JLabel titleLabel = new JLabel("Admin Panel");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(new Color(88, 28, 135));
        titleLabel.setBounds(300, 40, 200, 30);
        add(titleLabel);

        
        JButton backBtn = new JButton("⬅ Logout");
        backBtn.setBounds(20, 20, 120, 35);
        backBtn.setBackground(new Color(220, 53, 69));
        backBtn.setForeground(Color.WHITE);
        add(backBtn);

        backBtn.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        
        JButton addProductBtn = new JButton("Add Product");
        addProductBtn.setBounds(80, 120, 150, 40);
        addProductBtn.setBackground(new Color(34, 197, 94));
        addProductBtn.setForeground(Color.WHITE);
        add(addProductBtn);

        addProductBtn.addActionListener(e -> {
            String name = JOptionPane.showInputDialog(this, "Enter Product Name:");
            if (name == null || name.trim().isEmpty()) return;

            String price = JOptionPane.showInputDialog(this, "Enter Price:");
            String qty = JOptionPane.showInputDialog(this, "Enter Quantity:");

            FileUtil.appendLine("data/products.txt", name + "," + price + "," + qty);
            JOptionPane.showMessageDialog(this, "Product Added Successfully!");
        });

        
        JButton deleteProductBtn = new JButton("Delete Product");
        deleteProductBtn.setBounds(260, 120, 160, 40);
        deleteProductBtn.setBackground(new Color(249, 115, 22));
        deleteProductBtn.setForeground(Color.WHITE);
        add(deleteProductBtn);

        deleteProductBtn.addActionListener(e -> {
            String name = JOptionPane.showInputDialog(this, "Enter Product Name to delete:");
            if (name == null || name.trim().isEmpty()) return;

            FileUtil.deleteLine("data/products.txt", name);
            JOptionPane.showMessageDialog(this, "Product Deleted!");
        });

        
        JButton deleteUserBtn = new JButton("Delete User");
        deleteUserBtn.setBounds(450, 120, 150, 40);
        deleteUserBtn.setBackground(new Color(139, 92, 246));
        deleteUserBtn.setForeground(Color.WHITE);
        add(deleteUserBtn);

        deleteUserBtn.addActionListener(e -> {

            String user = JOptionPane.showInputDialog(this, "Enter Username to delete:");
            if (user == null || user.trim().isEmpty()) return;

            List<String> users = FileUtil.readFile("data/users.txt");
            boolean found = false;

            for (String u : users) {
                if (u.startsWith(user + ",")) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                JOptionPane.showMessageDialog(this, "User not found!");
                return;
            }

            // Remove from active users
            FileUtil.deleteLine("data/users.txt", user);

            // Add to deleted users file (avoid duplicates)
            List<String> deletedUsers = FileUtil.readFile("data/deleted_users.txt");
            if (!deletedUsers.contains(user)) {
                FileUtil.appendLine("data/deleted_users.txt", user);
            }

            JOptionPane.showMessageDialog(this, "User Deleted Successfully!");
        });

        
        JButton viewUsersBtn = new JButton("View User Details");
        viewUsersBtn.setBounds(150, 220, 200, 45);
        viewUsersBtn.setBackground(new Color(59, 130, 246));
        viewUsersBtn.setForeground(Color.WHITE);
        add(viewUsersBtn);

        viewUsersBtn.addActionListener(e -> showUsersTable());

        
        JButton billBtn = new JButton("User Bill Details");
        billBtn.setBounds(400, 220, 200, 45);
        billBtn.setBackground(new Color(234, 179, 8));
        billBtn.setForeground(Color.WHITE);
        add(billBtn);

        billBtn.addActionListener(e -> showBillsTable());

        setVisible(true);
    }

   
    private void showUsersTable() {

        JFrame frame = new JFrame("Registered Users");
        frame.setSize(500, 400);
        frame.setLocationRelativeTo(null);

        String[] columns = {"Username", "Password"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        List<String> users = FileUtil.readFile("data/users.txt");

        for (String u : users) {
            String[] data = u.split(",");
            if (data.length >= 2) {
                model.addRow(new Object[]{data[0], data[1]});
            }
        }

        JTable table = new JTable(model);
        frame.add(new JScrollPane(table));
        frame.setVisible(true);
    }

   
    private void showBillsTable() {

        JFrame frame = new JFrame("User Bill Details");
        frame.setSize(700, 400);
        frame.setLocationRelativeTo(null);

        String[] columns = {"Username", "Book", "Price", "Quantity", "Total"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        List<String> orders = FileUtil.readFile("data/orders.txt");

        for (String order : orders) {
            String[] data = order.split(",");
            if (data.length >= 5) {
                model.addRow(new Object[]{
                        data[0],
                        data[1],
                        data[2],
                        data[3],
                        data[4]
                });
            }
        }

        JTable table = new JTable(model);
        frame.add(new JScrollPane(table));
        frame.setVisible(true);
    }
}
