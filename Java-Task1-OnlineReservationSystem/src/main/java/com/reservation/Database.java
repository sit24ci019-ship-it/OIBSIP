
package com.reservation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Database {

    private static final String URL = "jdbc:sqlite:reservation.db";

    // Establish database connection
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Create reservations table
    public static void createTable() {

        String sql = "CREATE TABLE IF NOT EXISTS reservations (" +
                "pnr TEXT PRIMARY KEY, " +
                "passenger_name TEXT NOT NULL, " +
                "train_number TEXT NOT NULL, " +
                "train_name TEXT NOT NULL, " +
                "source TEXT NOT NULL, " +
                "destination TEXT NOT NULL, " +
                "journey_date TEXT NOT NULL, " +
                "class_type TEXT NOT NULL, " +
                "status TEXT DEFAULT 'BOOKED')";

        try (Connection con = getConnection()) {

            if (con == null) {
                return;
            }

            try (Statement stmt = con.createStatement()) {
                stmt.execute(sql);
                System.out.println("Database and Table Created Successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Save a new reservation
    public static boolean saveReservation(
            String pnr,
            String name,
            String number,
            String train,
            String source,
            String destination,
            String date,
            String classType) {

        String sql = "INSERT INTO reservations " +
                "(pnr, passenger_name, train_number, train_name, " +
                "source, destination, journey_date, class_type) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, pnr);
                ps.setString(2, name);
                ps.setString(3, number);
                ps.setString(4, train);
                ps.setString(5, source);
                ps.setString(6, destination);
                ps.setString(7, date);
                ps.setString(8, classType);

                ps.executeUpdate();
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Search reservation using PNR
    public static String searchReservation(String pnr) {

        String sql = "SELECT * FROM reservations WHERE pnr = ?";

        try (Connection con = getConnection()) {

            if (con == null) {
                return null;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, pnr);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        return "PNR: " + rs.getString("pnr") +
                                "\nPassenger: " + rs.getString("passenger_name") +
                                "\nTrain: " + rs.getString("train_name") +
                                "\nTrain Number: " + rs.getString("train_number") +
                                "\nSource: " + rs.getString("source") +
                                "\nDestination: " + rs.getString("destination") +
                                "\nJourney Date: " + rs.getString("journey_date") +
                                "\nClass: " + rs.getString("class_type") +
                                "\nStatus: " + rs.getString("status");
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Permanently delete reservation when cancelled
    public static boolean cancelReservation(String pnr) {

        String sql = "DELETE FROM reservations WHERE pnr = ?";

        try (Connection con = getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, pnr);

                int rowsDeleted = ps.executeUpdate();

                return rowsDeleted > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
