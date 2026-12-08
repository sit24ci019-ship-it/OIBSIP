
package com.reservation;

import javax.swing.*;
import java.awt.*;

public class SearchTicketFrame extends JFrame {

    public SearchTicketFrame() {

        setTitle("Search Ticket");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 15));
        panel.setBorder(
            BorderFactory.createEmptyBorder(30, 50, 30, 50)
        );

        JLabel title = new JLabel(
            "SEARCH YOUR TICKET",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 20));

        JTextField pnrField = new JTextField();
        JButton searchButton = new JButton("SEARCH TICKET");

        panel.add(title);
        panel.add(new JLabel("Enter PNR Number:"));
        panel.add(pnrField);
        panel.add(searchButton);

        add(panel);

        searchButton.addActionListener(e -> {

            String pnr = pnrField.getText().trim();

            if (pnr.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this, "Please enter your PNR number!"
                );

                return;
            }

            String result = Database.searchReservation(pnr);

            if (result != null) {

                JOptionPane.showMessageDialog(
                    this,
                    result,
                    "Reservation Details",
                    JOptionPane.INFORMATION_MESSAGE
                );

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "No reservation found for this PNR!"
                );
            }
        });

        setVisible(true);
    }
}
