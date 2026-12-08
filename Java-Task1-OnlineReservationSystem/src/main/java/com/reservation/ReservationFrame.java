
package com.reservation;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import java.awt.*;
import java.util.UUID;
import java.time.LocalDate;

import com.github.lgooddatepicker.components.DatePicker;
import com.github.lgooddatepicker.components.DatePickerSettings;

public class ReservationFrame extends JFrame {

    private final Color NAVY = new Color(17, 39, 73);
    private final Color BLUE = new Color(43, 105, 190);
    private final Color BG = new Color(245, 248, 253);
    private final Color TEXT = new Color(42, 55, 75);
    private final Color MUTED = new Color(125, 139, 158);
    private final Color BORDER = new Color(220, 228, 239);

    private static final int FIELD_HEIGHT = 40;

    public ReservationFrame() {

        setTitle("RailBook | Book Ticket");
        setSize(850, 780);
        setMinimumSize(new Dimension(800, 750));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // MAIN PANEL
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(25, 40, 25, 40));

        JPanel heading = new JPanel();
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        heading.setOpaque(false);

        JLabel brand = new JLabel("RAILBOOK");
        brand.setFont(new Font("Arial", Font.BOLD, 13));
        brand.setForeground(new Color(170, 200, 240));

        JLabel title = new JLabel("Book Your Journey");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
            "Enter your travel details to reserve your ticket."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(new Color(205, 218, 239));

        heading.add(brand);
        heading.add(Box.createVerticalStrut(10));
        heading.add(title);
        heading.add(Box.createVerticalStrut(7));
        heading.add(subtitle);

        JLabel trainIcon = new JLabel("🚆");
        trainIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 50));

        header.add(heading, BorderLayout.WEST);
        header.add(trainIcon, BorderLayout.EAST);

        // FORM AREA
        JPanel content = new JPanel(new BorderLayout(0, 18));
        content.setBackground(BG);
        content.setBorder(new EmptyBorder(25, 40, 25, 40));

        JLabel sectionTitle = new JLabel("Reservation Details");
        sectionTitle.setFont(new Font("Arial", Font.BOLD, 21));
        sectionTitle.setForeground(NAVY);

        JLabel sectionSubtitle = new JLabel(
            "Please provide the passenger and journey information."
        );
        sectionSubtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        sectionSubtitle.setForeground(MUTED);

        JPanel sectionHeading = new JPanel();
        sectionHeading.setLayout(new BoxLayout(sectionHeading, BoxLayout.Y_AXIS));
        sectionHeading.setOpaque(false);

        sectionHeading.add(sectionTitle);
        sectionHeading.add(Box.createVerticalStrut(6));
        sectionHeading.add(sectionSubtitle);

        // INPUT FIELDS
        JTextField passengerName = new JTextField();
        JTextField trainNumber = new JTextField();
        JTextField trainName = new JTextField();
        JTextField source = new JTextField();
        JTextField destination = new JTextField();

        trainName.setEditable(false);
        trainName.setBackground(new Color(239, 243, 249));

        styleField(passengerName);
        styleField(trainNumber);
        styleField(trainName);
        styleField(source);
        styleField(destination);

        // PASSENGER NAME - LETTERS AND SPACES ONLY
        setAllowedCharacters(passengerName, "[^\\p{L} ]");

        // TRAIN NUMBER PANEL
        JPanel trainNumberPanel = new JPanel();
        trainNumberPanel.setLayout(
            new BoxLayout(trainNumberPanel, BoxLayout.Y_AXIS)
        );
        trainNumberPanel.setOpaque(false);
        trainNumberPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // SHORTER TRAIN NUMBER FIELD
        trainNumber.setPreferredSize(
            new Dimension(180, FIELD_HEIGHT)
        );
        trainNumber.setMinimumSize(
            new Dimension(180, FIELD_HEIGHT)
        );
        trainNumber.setMaximumSize(
            new Dimension(180, FIELD_HEIGHT)
        );
        trainNumber.setAlignmentX(Component.LEFT_ALIGNMENT);

        trainNumberPanel.add(trainNumber);
        trainNumberPanel.add(Box.createVerticalStrut(4));

        // ERROR MESSAGE
        JLabel trainError = new JLabel(" ");
        trainError.setFont(new Font("Arial", Font.BOLD, 11));
        trainError.setForeground(new Color(205, 55, 55));
        trainError.setPreferredSize(new Dimension(250, 22));
        trainError.setMinimumSize(new Dimension(180, 22));
        trainError.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 22)
        );
        trainError.setAlignmentX(Component.LEFT_ALIGNMENT);

        trainNumberPanel.add(trainError);

        // TRAIN NUMBER PANEL HEIGHT
        trainNumberPanel.setPreferredSize(
            new Dimension(250, 70)
        );
        trainNumberPanel.setMinimumSize(
            new Dimension(180, 70)
        );

        // LIVE TRAIN NUMBER VALIDATION
        trainNumber.getDocument().addDocumentListener(
            new DocumentListener() {

                private void updateTrainName() {

                    String number = trainNumber.getText().trim();

                    trainName.setText("");

                    if (number.isEmpty()) {

                        trainError.setText(" ");
                    }
                    else if (!number.matches("[0-9]+")) {

                        trainError.setForeground(Color.RED);
                        trainError.setText(
                            "Only digits are allowed!"
                        );
                    }
                    else {

                        String name = TrainData.getTrainName(number);

                        if (name == null) {

                            trainError.setForeground(Color.RED);
                            trainError.setText(
                                "Train number invalid. Check again!"
                            );
                        }
                        else {

                            trainName.setText(name);

                            trainError.setForeground(
                                new Color(30, 150, 80)
                            );

                            trainError.setText(
                                "Valid train number"
                            );
                        }
                    }

                    trainError.revalidate();
                    trainError.repaint();
                    trainNumberPanel.revalidate();
                    trainNumberPanel.repaint();
                }

                @Override
                public void insertUpdate(DocumentEvent e) {
                    updateTrainName();
                }

                @Override
                public void removeUpdate(DocumentEvent e) {
                    updateTrainName();
                }

                @Override
                public void changedUpdate(DocumentEvent e) {
                    updateTrainName();
                }
            }
        );

        // DATE PICKER
        DatePickerSettings dateSettings = new DatePickerSettings();
        dateSettings.setAllowEmptyDates(false);

        DatePicker journeyDatePicker = new DatePicker(dateSettings);
        dateSettings.setDateRangeLimits(LocalDate.now(), null);

        styleControl(journeyDatePicker);

        // CLASS TYPE
        String[] classes = {
            "Sleeper",
            "AC 3 Tier",
            "AC 2 Tier",
            "AC First Class"
        };

        JComboBox<String> classType = new JComboBox<>(classes);
        classType.setFont(new Font("Arial", Font.PLAIN, 13));
        classType.setBackground(Color.WHITE);
        classType.setForeground(TEXT);
        styleControl(classType);

        // FORM CARD
        JPanel formCard = new JPanel(
            new GridLayout(4, 2, 22, 16)
        );

        formCard.setBackground(Color.WHITE);
        formCard.setBorder(
            BorderFactory.createCompoundBorder(
                new LineBorder(BORDER, 1),
                new EmptyBorder(25, 25, 25, 25)
            )
        );

        // ROW 1
        formCard.add(createFieldGroup(
            "PASSENGER NAME", passengerName
        ));

        formCard.add(createFieldGroup(
            "TRAIN NUMBER", trainNumberPanel
        ));

        // ROW 2
        formCard.add(createFieldGroup(
            "TRAIN NAME", trainName
        ));

        formCard.add(createFieldGroup(
            "CLASS TYPE", classType
        ));

        // ROW 3
        formCard.add(createFieldGroup(
            "SOURCE", source
        ));

        formCard.add(createFieldGroup(
            "DESTINATION", destination
        ));

        // ROW 4
        formCard.add(createFieldGroup(
            "JOURNEY DATE", journeyDatePicker
        ));

        // TRAVEL INFORMATION
        JPanel notePanel = new JPanel();
        notePanel.setLayout(new BoxLayout(notePanel, BoxLayout.Y_AXIS));
        notePanel.setOpaque(false);

        JLabel noteTitle = new JLabel("TRAVEL INFORMATION");
        noteTitle.setFont(new Font("Arial", Font.BOLD, 11));
        noteTitle.setForeground(BLUE);

        JLabel noteText = new JLabel(
            "<html><div style='width:190px;'>" +
            "Please check your train number and journey details " +
            "before confirming your reservation.</div></html>"
        );
        noteText.setFont(new Font("Arial", Font.PLAIN, 12));
        noteText.setForeground(MUTED);

        notePanel.add(noteTitle);
        notePanel.add(Box.createVerticalStrut(8));
        notePanel.add(noteText);

        formCard.add(notePanel);

        // BOOKING BUTTON
        JButton bookButton = new JButton("CONFIRM BOOKING  →");
        bookButton.setFont(new Font("Arial", Font.BOLD, 14));
        bookButton.setForeground(Color.WHITE);
        bookButton.setBackground(BLUE);
        bookButton.setFocusPainted(false);
        bookButton.setBorderPainted(false);
        bookButton.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );
        bookButton.setPreferredSize(new Dimension(230, 45));

        // BUTTON HOVER EFFECT
        bookButton.addMouseListener(
            new java.awt.event.MouseAdapter() {

                @Override
                public void mouseEntered(java.awt.event.MouseEvent e) {
                    bookButton.setBackground(NAVY);
                }

                @Override
                public void mouseExited(java.awt.event.MouseEvent e) {
                    bookButton.setBackground(BLUE);
                }
            }
        );

        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.RIGHT)
        );
        buttonPanel.setOpaque(false);
        buttonPanel.add(bookButton);

        // FORM CONTENT
        JPanel formContent = new JPanel(
            new BorderLayout(0, 18)
        );
        formContent.setOpaque(false);

        formContent.add(formCard, BorderLayout.CENTER);
        formContent.add(buttonPanel, BorderLayout.SOUTH);

        content.add(sectionHeading, BorderLayout.NORTH);
        content.add(formContent, BorderLayout.CENTER);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(content, BorderLayout.CENTER);

        add(mainPanel);

        // BOOKING FUNCTIONALITY
        bookButton.addActionListener(e -> {

            String name = passengerName.getText().trim();
            String number = trainNumber.getText().trim();
            String from = source.getText().trim();
            String to = destination.getText().trim();

            LocalDate selectedDate = journeyDatePicker.getDate();

            String selectedClass =
                classType.getSelectedItem().toString();

            // PASSENGER NAME VALIDATION
            if (name.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please enter passenger name!",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
                );

                passengerName.requestFocus();
                return;
            }

            // TRAIN NUMBER VALIDATION
            if (number.isEmpty()) {

                trainError.setForeground(Color.RED);
                trainError.setText("Enter train number!");
                trainNumber.requestFocus();
                return;
            }

            if (!number.matches("[0-9]+")) {

                trainError.setForeground(Color.RED);
                trainError.setText(
                    "Only digits are allowed!"
                );

                trainNumber.requestFocus();
                return;
            }

            String validTrainName = TrainData.getTrainName(number);

            if (validTrainName == null) {

                trainError.setForeground(Color.RED);
                trainError.setText(
                    "Train number invalid. Check again!"
                );

                trainNumber.requestFocus();
                return;
            }

            // SOURCE AND DESTINATION VALIDATION
            if (from.isEmpty() || to.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please enter source and destination!",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            if (from.equalsIgnoreCase(to)) {

                JOptionPane.showMessageDialog(
                    this,
                    "Source and destination cannot be the same!",
                    "Invalid Journey",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            // DATE VALIDATION
            if (selectedDate == null) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please select journey date!",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            if (selectedDate.isBefore(LocalDate.now())) {

                JOptionPane.showMessageDialog(
                    this,
                    "Journey date cannot be in the past!",
                    "Invalid Date",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            String date = selectedDate.toString();

            // GENERATE PNR
            String pnr = UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 10)
                .toUpperCase();

            // SAVE RESERVATION
            boolean saved;

            try {

                saved = Database.saveReservation(
                    pnr,
                    name,
                    number,
                    validTrainName,
                    from,
                    to,
                    date,
                    selectedClass
                );

            } catch (Exception ex) {

                ex.printStackTrace();

                JOptionPane.showMessageDialog(
                    this,
                    "Database error: " + ex.getMessage(),
                    "Booking Error",
                    JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            // BOOKING RESULT
            if (saved) {

                JOptionPane.showMessageDialog(
                    this,

                    "TICKET BOOKED SUCCESSFULLY!\n\n" +
                    "PNR Number: " + pnr +
                    "\nPassenger: " + name +
                    "\nTrain Number: " + number +
                    "\nTrain Name: " + validTrainName +
                    "\nClass: " + selectedClass +
                    "\nSource: " + from +
                    "\nDestination: " + to +
                    "\nJourney Date: " + date,

                    "Booking Confirmed",

                    JOptionPane.INFORMATION_MESSAGE
                );

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Booking Failed! Please check the database connection and try again.",
                    "Booking Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        setVisible(true);
    }

    // PASSENGER NAME INPUT FILTER
    private void setAllowedCharacters(
        JTextField field,
        String blockedPattern
    ) {

        javax.swing.text.AbstractDocument document =
            (javax.swing.text.AbstractDocument) field.getDocument();

        document.setDocumentFilter(
            new javax.swing.text.DocumentFilter() {

                @Override
                public void insertString(
                    FilterBypass fb,
                    int offset,
                    String text,
                    javax.swing.text.AttributeSet attr
                ) throws javax.swing.text.BadLocationException {

                    if (text != null) {

                        String filtered =
                            text.replaceAll(blockedPattern, "");

                        super.insertString(
                            fb, offset, filtered, attr
                        );
                    }
                }

                @Override
                public void replace(
                    FilterBypass fb,
                    int offset,
                    int length,
                    String text,
                    javax.swing.text.AttributeSet attrs
                ) throws javax.swing.text.BadLocationException {

                    if (text != null) {

                        String filtered =
                            text.replaceAll(blockedPattern, "");

                        super.replace(
                            fb, offset, length, filtered, attrs
                        );
                    }
                }
            }
        );
    }

    // FIELD GROUP DESIGN
    private JPanel createFieldGroup(
        String labelText,
        JComponent field
    ) {

        JPanel group = new JPanel();
        group.setLayout(new BoxLayout(group, BoxLayout.Y_AXIS));
        group.setOpaque(false);

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.BOLD, 11));
        label.setForeground(TEXT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        group.add(label);
        group.add(Box.createVerticalStrut(9));
        group.add(field);

        return group;
    }

    // COMMON CONTROL SIZE
    private void styleControl(JComponent component) {

        component.setPreferredSize(
            new Dimension(250, FIELD_HEIGHT)
        );

        component.setMinimumSize(
            new Dimension(100, FIELD_HEIGHT)
        );

        component.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, FIELD_HEIGHT)
        );

        component.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // TEXT FIELD DESIGN
    private void styleField(JTextField field) {

        field.setFont(new Font("Arial", Font.PLAIN, 13));
        field.setForeground(TEXT);
        field.setBackground(new Color(249, 251, 254));
        field.setCaretColor(BLUE);

        field.setBorder(
            BorderFactory.createCompoundBorder(
                new LineBorder(BORDER, 1),
                new EmptyBorder(8, 11, 8, 11)
            )
        );

        styleControl(field);
    }
}
