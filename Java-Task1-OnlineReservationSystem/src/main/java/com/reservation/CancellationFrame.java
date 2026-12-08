
package com.reservation;

import javax.swing.*;
import java.awt.*;

public class CancellationFrame extends JFrame {

    private String fetchedPnr = null;

    public CancellationFrame() {

        setTitle("Cancel Train Ticket");
        setSize(600, 520);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));

        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        JLabel title = new JLabel(
            "TICKET CANCELLATION",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 24));

        JPanel searchPanel = new JPanel(new BorderLayout(10, 8));

        JLabel pnrLabel = new JLabel("Enter PNR Number:");
        pnrLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JTextField pnrField = new JTextField();
        pnrField.setFont(new Font("Arial", Font.PLAIN, 15));

        JButton fetchButton = new JButton("FETCH DETAILS");

        JPanel inputPanel = new JPanel(new BorderLayout(10, 0));

        inputPanel.add(pnrField, BorderLayout.CENTER);
        inputPanel.add(fetchButton, BorderLayout.EAST);

        searchPanel.add(pnrLabel, BorderLayout.NORTH);
        searchPanel.add(inputPanel, BorderLayout.CENTER);

        JLabel detailsTitle = new JLabel("BOOKING DETAILS");
        detailsTitle.setFont(new Font("Arial", Font.BOLD, 16));

        JTextArea detailsArea = new JTextArea();

        detailsArea.setEditable(false);
        detailsArea.setFont(new Font("Arial", Font.PLAIN, 14));
        detailsArea.setMargin(new Insets(12, 12, 12, 12));

        JScrollPane scrollPane = new JScrollPane(detailsArea);

        JPanel detailsPanel = new JPanel(new BorderLayout(5, 10));

        detailsPanel.add(detailsTitle, BorderLayout.NORTH);
        detailsPanel.add(scrollPane, BorderLayout.CENTER);

        JButton cancelButton =
            new JButton("CONFIRM CANCELLATION");

        cancelButton.setFont(new Font("Arial", Font.BOLD, 15));
        cancelButton.setEnabled(false);

        JPanel topPanel = new JPanel(new BorderLayout(10, 20));

        topPanel.add(title, BorderLayout.NORTH);
        topPanel.add(searchPanel, BorderLayout.CENTER);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(detailsPanel, BorderLayout.CENTER);
        mainPanel.add(cancelButton, BorderLayout.SOUTH);

        add(mainPanel);

        // FETCH BOOKING DETAILS
        fetchButton.addActionListener(e -> {

            String pnr = pnrField.getText().trim();

            if (pnr.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please enter your PNR number!",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            String result = Database.searchReservation(pnr);

            if (result != null && result.contains("Status: BOOKED")) {

                detailsArea.setText(result);

                fetchedPnr = pnr;

                pnrField.setEditable(false);

                cancelButton.setEnabled(true);

            } else {

                detailsArea.setText("");

                fetchedPnr = null;

                cancelButton.setEnabled(false);

                JOptionPane.showMessageDialog(
                    this,
                    "No active booking found for this PNR!",
                    "Booking Not Found",
                    JOptionPane.WARNING_MESSAGE
                );
            }
        });

        // CONFIRM CANCELLATION
        cancelButton.addActionListener(e -> {

            if (fetchedPnr == null) {
                return;
            }

            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to cancel this ticket?",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );

            if (choice == JOptionPane.YES_OPTION) {

                boolean cancelled =
                    Database.cancelReservation(fetchedPnr);

                if (cancelled) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Ticket Cancelled Successfully!\n" +
                        "The reservation has been deleted from the database.",
                        "Cancellation Successful",
                        JOptionPane.INFORMATION_MESSAGE
                    );

                    detailsArea.setText(
                        "This ticket has been cancelled and deleted."
                    );

                    fetchedPnr = null;

                    pnrField.setText("");
                    pnrField.setEditable(true);

                    cancelButton.setEnabled(false);

                } else {

                    JOptionPane.showMessageDialog(
                        this,
                        "Cancellation Failed! Please try again.",
                        "Cancellation Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });

        setVisible(true);
    }
}
