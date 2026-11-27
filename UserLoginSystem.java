

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class UserLoginSystem extends JFrame {
    private JTextField txtUsername, txtName, txtAddress, txtPhone;
    private JPasswordField txtPassword, txtRegisterPassword;
    private JButton btnLogin, btnRegister, btnSwitchToRegister, btnSwitchToLogin;
    private JPanel loginPanel, registerPanel;
    private JLabel lblMessage, lblTitle, lblImage;

    public UserLoginSystem() {
        setTitle("Backbencher Travellers");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        ImageIcon icon = new ImageIcon("shuvo1.jpg");
        lblImage = new JLabel(icon);

        loginPanel = new JPanel();
        loginPanel.setLayout(null);
        loginPanel.setBounds(0, 0, 700, 600);

        lblTitle = new JLabel("Backbencher Travellers");
        lblTitle.setFont(new Font("Serif", Font.BOLD, 24));
        lblTitle.setBounds(150, 20, 400, 30);
        loginPanel.add(lblTitle);

        lblImage.setBounds(150, 60, 400, 200);
        loginPanel.add(lblImage);

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setBounds(150, 280, 100, 30);
        txtUsername = new JTextField(15);
        txtUsername.setBounds(250, 280, 200, 30);
        loginPanel.add(lblUsername);
        loginPanel.add(txtUsername);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(150, 320, 100, 30);
        txtPassword = new JPasswordField(15);
        txtPassword.setBounds(250, 320, 200, 30);
        loginPanel.add(lblPassword);
        loginPanel.add(txtPassword);

        lblMessage = new JLabel("If you don't have an account, you may register");
        lblMessage.setHorizontalAlignment(SwingConstants.CENTER);
        lblMessage.setBounds(150, 360, 400, 30);
        loginPanel.add(lblMessage);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(150, 400, 100, 30);
        loginPanel.add(btnLogin);

        btnSwitchToRegister = new JButton("Register");
        btnSwitchToRegister.setBounds(350, 400, 100, 30);
        loginPanel.add(btnSwitchToRegister);

        registerPanel = new JPanel();
        registerPanel.setLayout(null);
        registerPanel.setBounds(0, 0, 700, 600);
        registerPanel.setVisible(false);

        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(100, 20, 100, 30);
        txtName = new JTextField(15);
        txtName.setBounds(200, 20, 200, 30);
        registerPanel.add(lblName);
        registerPanel.add(txtName);

        JLabel lblAddress = new JLabel("Address:");
        lblAddress.setBounds(100, 60, 100, 30);
        txtAddress = new JTextField(15);
        txtAddress.setBounds(200, 60, 200, 30);
        registerPanel.add(lblAddress);
        registerPanel.add(txtAddress);

        JLabel lblPhone = new JLabel("Phone:");
        lblPhone.setBounds(100, 100, 100, 30);
        txtPhone = new JTextField(15);
        txtPhone.setBounds(200, 100, 200, 30);
        registerPanel.add(lblPhone);
        registerPanel.add(txtPhone);

        JLabel lblRegisterPassword = new JLabel("Password:");
        lblRegisterPassword.setBounds(100, 140, 100, 30);
        txtRegisterPassword = new JPasswordField(15);
        txtRegisterPassword.setBounds(200, 140, 200, 30);
        registerPanel.add(lblRegisterPassword);
        registerPanel.add(txtRegisterPassword);

        btnRegister = new JButton("Register");
        btnRegister.setBounds(200, 180, 100, 30);
        registerPanel.add(btnRegister);

        btnSwitchToLogin = new JButton("Back to Login");
        btnSwitchToLogin.setBounds(200, 220, 200, 30);
        registerPanel.add(btnSwitchToLogin);

        add(loginPanel);
        add(registerPanel);

        btnSwitchToRegister.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loginPanel.setVisible(false);
                registerPanel.setVisible(true);
            }
        });

        btnSwitchToLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                registerPanel.setVisible(false);
                loginPanel.setVisible(true);
            }
        });

        btnRegister.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = txtName.getText();
                String address = txtAddress.getText();
                String phone = txtPhone.getText();
                String password = new String(txtRegisterPassword.getPassword());

                if (name.isEmpty() || address.isEmpty() || phone.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "All fields are required!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try (BufferedWriter writer = new BufferedWriter(new FileWriter("users.txt", true))) {
                    writer.write(name + "," + address + "," + phone + "," + password + "\n");
                    JOptionPane.showMessageDialog(null, "Registration successful!", "Success", JOptionPane.INFORMATION_MESSAGE);

                    txtName.setText("");
                    txtAddress.setText("");
                    txtPhone.setText("");
                    txtRegisterPassword.setText("");

                    registerPanel.setVisible(false);
                    loginPanel.setVisible(true);

                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        });

        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = txtUsername.getText();
                String password = new String(txtPassword.getPassword());

                if (username.equals("admin") && password.equals("admin")) {
                    JOptionPane.showMessageDialog(null, "Admin Login successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    new TravelManagementSystem();
                    dispose();
                } else if (validateLogin(username, password)) {
                    JOptionPane.showMessageDialog(null, "Login successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    new start();
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid username or password.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        setVisible(true);
    }

    private boolean validateLogin(String username, String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader("users.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                String user = parts[0];
                String pass = parts[3];

                if (user.equals(username) && pass.equals(password)) {
                    return true;
                }
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        return false;
    }

    public static void main(String[] args) {
        new UserLoginSystem();
    }
}
