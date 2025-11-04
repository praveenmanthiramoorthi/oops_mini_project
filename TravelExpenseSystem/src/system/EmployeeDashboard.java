package system;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class EmployeeDashboard extends JFrame {

    private JTable expenseTable;
    private DefaultTableModel model;
    private String username;

    public EmployeeDashboard(String username) {
        this.username = username;

        setTitle("Employee Dashboard - Travel Expense Reimbursement");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(70, 130, 180));
        topPanel.setBorder(new EmptyBorder(10, 20, 10, 20));

        JLabel title = new JLabel("Travel Expense Reimbursement System", JLabel.LEFT);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        topPanel.add(title, BorderLayout.WEST);

        JLabel userLabel = new JLabel("Welcome, " + username + "  ");
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        userLabel.setForeground(Color.WHITE);
        topPanel.add(userLabel, BorderLayout.EAST);

        String[] columnNames = {"Date", "Title", "Amount (₹)", "Proof", "Status"};
        model = new DefaultTableModel(columnNames, 0);
        expenseTable = new JTable(model);
        expenseTable.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(expenseTable);
        scrollPane.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(new EmptyBorder(15, 10, 15, 10));

        JButton addButton = new JButton("Add Expense");
        JButton refreshButton = new JButton("Refresh");
        JButton logoutButton = new JButton("Logout");

        styleButton(addButton, new Color(60, 179, 113));
        styleButton(refreshButton, new Color(70, 130, 180));
        styleButton(logoutButton, new Color(220, 53, 69));

        buttonPanel.add(addButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(logoutButton);

        setLayout(new BorderLayout());
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        loadUserExpenses();

        addButton.addActionListener(e -> new AddExpenseFrame(username));
        refreshButton.addActionListener(e -> loadUserExpenses());
        logoutButton.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        setVisible(true);
    }

    private void styleButton(JButton button, Color bgColor) {
        button.setFocusPainted(false);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
    }

    private void loadUserExpenses() {
        model.setRowCount(0);
        List<String[]> expenses = ExpenseDataHandler.loadExpenses(username, false);
        for (String[] exp : expenses) {
            model.addRow(new Object[]{exp[1], exp[2], exp[3], exp[4], exp[5]});
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EmployeeDashboard("emp1"));
    }
}
