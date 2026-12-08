
package com.reservation;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {

    private final Color NAVY = new Color(17, 39, 73);
    private final Color BLUE = new Color(43, 105, 190);
    private final Color LIGHT_BG = new Color(245, 248, 253);
    private final Color TEXT = new Color(42, 55, 75);
    private final Color MUTED = new Color(125, 139, 158);

    public LoginFrame() {

        setTitle("RailBook | Online Reservation System");
        setSize(850, 520);
        setMinimumSize(new Dimension(750, 480));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridLayout(1, 2));
        mainPanel.setBackground(Color.WHITE);

        // LEFT WELCOME PANEL
        JPanel welcomePanel = new JPanel();
        welcomePanel.setLayout(new BoxLayout(welcomePanel, BoxLayout.Y_AXIS));
        welcomePanel.setBackground(NAVY);
        welcomePanel.setBorder(
            new EmptyBorder(55, 40, 45, 40)
        );

        JLabel brand = new JLabel("RAILBOOK");
        brand.setFont(new Font("Arial", Font.BOLD, 25));
        brand.setForeground(Color.WHITE);
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel icon = new JLabel("🚆");
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 65));
        icon.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel welcomeTitle = new JLabel(
            "<html>Welcome<br>Back!</html>"
        );
        welcomeTitle.setFont(new Font("Arial", Font.BOLD, 38));
        welcomeTitle.setForeground(Color.WHITE);
        welcomeTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel welcomeText = new JLabel(
            "<html>Your journey starts here.<br>" +
            "Book your tickets and travel<br>" +
            "with comfort and ease.</html>"
        );
        welcomeText.setFont(new Font("Arial", Font.PLAIN, 15));
        welcomeText.setForeground(new Color(205, 218, 239));
        welcomeText.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel footer = new JLabel(
            "SIMPLE  •  FAST  •  RELIABLE"
        );
        footer.setFont(new Font("Arial", Font.BOLD, 11));
        footer.setForeground(new Color(157, 185, 220));
        footer.setAlignmentX(Component.LEFT_ALIGNMENT);

        welcomePanel.add(brand);
        welcomePanel.add(Box.createVerticalStrut(65));
        welcomePanel.add(icon);
        welcomePanel.add(Box.createVerticalStrut(15));
        welcomePanel.add(welcomeTitle);
        welcomePanel.add(Box.createVerticalStrut(15));
        welcomePanel.add(welcomeText);
        welcomePanel.add(Box.createVerticalGlue());
        welcomePanel.add(footer);

        // RIGHT LOGIN PANEL
        JPanel loginPanel = new JPanel(new GridBagLayout());
        loginPanel.setBackground(Color.WHITE);
        loginPanel.setBorder(
            new EmptyBorder(40, 45, 40, 45)
        );

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(Color.WHITE);

        JLabel loginTitle = new JLabel("Sign In");
        loginTitle.setFont(new Font("Arial", Font.BOLD, 32));
        loginTitle.setForeground(NAVY);
        loginTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel(
            "Enter your credentials to continue"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(MUTED);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Username
        JLabel usernameLabel = new JLabel("USERNAME");
        styleLabel(usernameLabel);

        JTextField username = new JTextField();
        styleField(username);
        username.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 43)
        );
        username.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Password
        JLabel passwordLabel = new JLabel("PASSWORD");
        styleLabel(passwordLabel);

        JPasswordField password = new JPasswordField();
        styleField(password);
        password.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 43)
        );
        password.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Login button
        JButton loginButton = new JButton("LOGIN  →");
        loginButton.setFont(new Font("Arial", Font.BOLD, 15));
        loginButton.setForeground(Color.WHITE);
        loginButton.setBackground(BLUE);
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );
        loginButton.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 46)
        );
        loginButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        loginButton.addMouseListener(
            new java.awt.event.MouseAdapter() {

                public void mouseEntered(
                    java.awt.event.MouseEvent e) {
                    loginButton.setBackground(NAVY);
                }

                public void mouseExited(
                    java.awt.event.MouseEvent e) {
                    loginButton.setBackground(BLUE);
                }
            }
        );

        JLabel bottomText = new JLabel(
            "ONLINE RESERVATION SYSTEM"
        );
        bottomText.setFont(new Font("Arial", Font.BOLD, 10));
        bottomText.setForeground(MUTED);
        bottomText.setAlignmentX(Component.LEFT_ALIGNMENT);

        formPanel.add(loginTitle);
        formPanel.add(Box.createVerticalStrut(8));
        formPanel.add(subtitle);
        formPanel.add(Box.createVerticalStrut(35));

        formPanel.add(usernameLabel);
        formPanel.add(Box.createVerticalStrut(8));
        formPanel.add(username);
        formPanel.add(Box.createVerticalStrut(22));

        formPanel.add(passwordLabel);
        formPanel.add(Box.createVerticalStrut(8));
        formPanel.add(password);
        formPanel.add(Box.createVerticalStrut(28));

        formPanel.add(loginButton);
        formPanel.add(Box.createVerticalStrut(30));
        formPanel.add(bottomText);

        formPanel.setPreferredSize(new Dimension(310, 350));

        loginPanel.add(formPanel);

        mainPanel.add(welcomePanel);
        mainPanel.add(loginPanel);

        add(mainPanel);

        // LOGIN FUNCTIONALITY
        loginButton.addActionListener(e -> {

            String user = username.getText().trim();
            String pass = new String(password.getPassword());

            if (user.equals("admin") && pass.equals("admin123")) {

                JOptionPane.showMessageDialog(
                    this,
                    "Welcome! Login Successful.",
                    "Login Successful",
                    JOptionPane.INFORMATION_MESSAGE
                );

                dispose();
                new DashboardFrame();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Invalid Username or Password!",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
                );

                password.setText("");
                password.requestFocus();
            }
        });

        // Press Enter to login
        getRootPane().setDefaultButton(loginButton);

        setVisible(true);
    }

    private void styleLabel(JLabel label) {
        label.setFont(new Font("Arial", Font.BOLD, 11));
        label.setForeground(TEXT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void styleField(JTextField field) {
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setForeground(TEXT);
        field.setBackground(LIGHT_BG);
        field.setCaretColor(BLUE);
        field.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(220, 228, 239), 1
                ),
                new EmptyBorder(8, 12, 8, 12)
            )
        );
    }
}
