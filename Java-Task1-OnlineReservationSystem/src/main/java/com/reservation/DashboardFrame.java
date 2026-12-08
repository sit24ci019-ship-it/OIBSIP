
package com.reservation;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class DashboardFrame extends JFrame {

    private final Color NAVY = new Color(17, 39, 73);
    private final Color BLUE = new Color(43, 105, 190);
    private final Color BG = new Color(245, 248, 253);
    private final Color MUTED = new Color(125, 139, 158);
    private final Color BORDER = new Color(225, 232, 242);

    public DashboardFrame() {

        setTitle("RAILBOOK - Dashboard");
        setSize(950, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // MAIN PANEL
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(25, 40, 25, 40));

        JPanel headerText = new JPanel();
        headerText.setOpaque(false);
        headerText.setLayout(
            new BoxLayout(headerText, BoxLayout.Y_AXIS)
        );

        JLabel logo = new JLabel("RAILBOOK");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 27));
        logo.setForeground(Color.WHITE);

        JLabel welcome = new JLabel("Welcome back!");
        welcome.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        welcome.setForeground(new Color(210, 220, 235));

        headerText.add(logo);
        headerText.add(Box.createVerticalStrut(5));
        headerText.add(welcome);

        JLabel trainIcon = new JLabel("🚆");
        trainIcon.setFont(
            new Font("Segoe UI Emoji", Font.PLAIN, 42)
        );

        header.add(headerText, BorderLayout.WEST);
        header.add(trainIcon, BorderLayout.EAST);

        // CONTENT
        JPanel content = new JPanel(new BorderLayout(0, 30));
        content.setBackground(BG);
        content.setBorder(
            new EmptyBorder(38, 40, 25, 40)
        );

        // HEADING
        JPanel headingPanel = new JPanel();
        headingPanel.setOpaque(false);
        headingPanel.setLayout(
            new BoxLayout(headingPanel, BoxLayout.Y_AXIS)
        );

        JLabel heading = new JLabel(
            "What would you like to do?"
        );
        heading.setFont(
            new Font("Segoe UI", Font.BOLD, 25)
        );
        heading.setForeground(NAVY);

        JLabel subtitle = new JLabel(
            "Choose an option to manage your train reservations."
        );
        subtitle.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
        );
        subtitle.setForeground(MUTED);

        headingPanel.add(heading);
        headingPanel.add(Box.createVerticalStrut(8));
        headingPanel.add(subtitle);

        // CARDS PANEL
        JPanel cardsPanel = new JPanel(
            new GridLayout(1, 3, 22, 0)
        );
        cardsPanel.setOpaque(false);

        cardsPanel.add(createCard(
            "01",
            "Book a Ticket",
            "Reserve your seat and plan your next journey.",
            "BOOK TICKET",
            () -> {

                try {
                    new ReservationFrame();

                } catch (Exception ex) {

                    ex.printStackTrace();

                    JOptionPane.showMessageDialog(
                        this,
                        "Unable to open reservation form:\n"
                            + ex.getMessage(),
                        "Booking Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        ));

        cardsPanel.add(createCard(
            "02",
            "Search Ticket",
            "Find your reservation using your PNR number.",
            "SEARCH TICKET",
            () -> new SearchTicketFrame()
        ));

        cardsPanel.add(createCard(
            "03",
            "Cancel Ticket",
            "Retrieve your booking and cancel your ticket.",
            "CANCEL TICKET",
            () -> new CancellationFrame()
        ));

        content.add(headingPanel, BorderLayout.NORTH);
        content.add(cardsPanel, BorderLayout.CENTER);

        // EXIT BUTTON
        JButton exitButton = new JButton("EXIT");

        exitButton.setFont(
            new Font("Segoe UI", Font.BOLD, 13)
        );
        exitButton.setForeground(NAVY);
        exitButton.setBackground(Color.WHITE);
        exitButton.setFocusPainted(false);
        exitButton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        exitButton.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(215, 223, 235)
                ),
                new EmptyBorder(10, 28, 10, 28)
            )
        );

        exitButton.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to exit?",
                "Exit RAILBOOK",
                JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        JPanel bottomPanel = new JPanel(
            new FlowLayout(FlowLayout.RIGHT)
        );

        bottomPanel.setBackground(BG);
        bottomPanel.setBorder(
            new EmptyBorder(0, 30, 20, 40)
        );

        bottomPanel.add(exitButton);

        // ADD TO MAIN PANEL
        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(content, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        setVisible(true);
    }

    // CARD DESIGN
    private JPanel createCard(
        String number,
        String title,
        String description,
        String buttonText,
        Runnable action
    ) {

        JPanel card = new JPanel(new BorderLayout());

        card.setBackground(Color.WHITE);

        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1),
                new EmptyBorder(25, 22, 25, 22)
            )
        );

        // CARD TEXT AREA
        JPanel textPanel = new JPanel();
        textPanel.setOpaque(false);

        textPanel.setLayout(
            new BoxLayout(textPanel, BoxLayout.Y_AXIS)
        );

        // NUMBER
        JLabel numberLabel = new JLabel(number);
        numberLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 15)
        );
        numberLabel.setForeground(BLUE);
        numberLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // TITLE
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 19)
        );
        titleLabel.setForeground(NAVY);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // DESCRIPTION
        JTextArea descriptionLabel = new JTextArea(description);

        descriptionLabel.setFont(
            new Font("Segoe UI", Font.PLAIN, 13)
        );
        descriptionLabel.setForeground(MUTED);
        descriptionLabel.setLineWrap(true);
        descriptionLabel.setWrapStyleWord(true);
        descriptionLabel.setEditable(false);
        descriptionLabel.setFocusable(false);
        descriptionLabel.setOpaque(false);

        descriptionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // CONSISTENT DESCRIPTION HEIGHT
        descriptionLabel.setPreferredSize(
            new Dimension(220, 65)
        );
        descriptionLabel.setMinimumSize(
            new Dimension(100, 65)
        );
        descriptionLabel.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 65)
        );

        // ADD TEXT COMPONENTS
        textPanel.add(numberLabel);
        textPanel.add(Box.createVerticalStrut(25));

        textPanel.add(titleLabel);
        textPanel.add(Box.createVerticalStrut(12));

        textPanel.add(descriptionLabel);

        // BUTTON
        JButton button = new JButton(buttonText);

        button.setFont(
            new Font("Segoe UI", Font.BOLD, 12)
        );

        button.setForeground(Color.WHITE);
        button.setBackground(BLUE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        button.setPreferredSize(
            new Dimension(220, 46)
        );
        button.setMinimumSize(
            new Dimension(150, 46)
        );
        button.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 46)
        );

        button.addMouseListener(
            new java.awt.event.MouseAdapter() {

                @Override
                public void mouseEntered(
                    java.awt.event.MouseEvent e
                ) {
                    button.setBackground(NAVY);
                }

                @Override
                public void mouseExited(
                    java.awt.event.MouseEvent e
                ) {
                    button.setBackground(BLUE);
                }
            }
        );

        button.addActionListener(e -> action.run());

        // CARD LAYOUT
        card.add(textPanel, BorderLayout.CENTER);
        card.add(button, BorderLayout.SOUTH);

        return card;
    }
}
