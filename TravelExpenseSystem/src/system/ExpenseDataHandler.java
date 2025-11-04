package system;

import java.sql.*;
import java.util.*;

public class ExpenseDataHandler {

    // ✅ Save expense to database
    public static void saveExpense(String username, String date, String title, String amount, String proof, String status) {
        try (Connection con = DBConnection.getConnection()) {
            String query = "INSERT INTO expenses (username, date, title, amount, proof, status) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, username);
            ps.setString(2, date);
            ps.setString(3, title);
            ps.setString(4, amount);
            ps.setString(5, proof);
            ps.setString(6, status);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ✅ Load expenses for a user (or all if admin)
    public static List<String[]> loadExpenses(String username, boolean isAdmin) {
        List<String[]> expenses = new ArrayList<>();

        String query = isAdmin
                ? "SELECT * FROM expenses"
                : "SELECT * FROM expenses WHERE username = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            if (!isAdmin) {
                ps.setString(1, username);
            }

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String[] data = {
                    rs.getString("username"),
                    rs.getString("date"),
                    rs.getString("title"),
                    rs.getString("amount"),
                    rs.getString("proof"),
                    rs.getString("status")
                };
                expenses.add(data);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return expenses;
    }

    // ✅ Update expense status
    public static void updateExpenseStatus(String username, String title, String newStatus) {
        String query = "UPDATE expenses SET status = ? WHERE username = ? AND title = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, newStatus);
            ps.setString(2, username);
            ps.setString(3, title);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
