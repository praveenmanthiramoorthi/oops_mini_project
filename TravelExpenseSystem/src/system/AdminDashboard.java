package system;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class AdminDashboard extends JFrame {

    private JTable expenseTable;
    private DefaultTableModel model;

    public AdminDashboard() {
        setTitle("Admin Dashboard - Travel Expense Reimbursement System");
        setSize(850, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(70, 130, 180));
        topPanel.setBorder(new EmptyBorder(10, 20, 10, 20));

        JLabel title = new JLabel("Admin Dashboard", JLabel.LEFT);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        topPanel.add(title, BorderLayout.WEST);

        JButton logoutBtn = new JButton("Logout");
        styleButton(logoutBtn, new Color(220, 53, 69));
        topPanel.add(logoutBtn, BorderLayout.EAST);

        String[] cols = {"Employee", "Date", "Title", "Amount", "Proof", "Status"};
        model = new DefaultTableModel(cols, 0);
        expenseTable = new JTable(model);
        expenseTable.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(expenseTable);
        scrollPane.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel btnPanel = new JPanel();
        JButton approveBtn = new JButton("Approve");
        JButton rejectBtn = new JButton("Reject");
        styleButton(approveBtn, new Color(60, 179, 113));
        styleButton(rejectBtn, new Color(220, 53, 69));
        btnPanel.add(approveBtn);
        btnPanel.add(rejectBtn);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        loadAllExpenses();

        approveBtn.addActionListener(e -> updateStatus("Approved"));
        rejectBtn.addActionListener(e -> updateStatus("Rejected"));
        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        setVisible(true);
    }

    private void loadAllExpenses() {
        model.setRowCount(0);
        List<String[]> all = ExpenseDataHandler.loadExpenses("", true);
        for (String[] exp : all) {
            model.addRow(new Object[]{exp[0], exp[1], exp[2], exp[3], exp[4], exp[5]});
        }
    }

    private void updateStatus(String newStatus) {
        int row = expenseTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select an expense first!");
            return;
        }

        String user = model.getValueAt(row, 0).toString();
        String date = model.getValueAt(row, 1).toString();
        String title = model.getValueAt(row, 2).toString();

        ExpenseDataHandler.updateExpenseStatus(user, date, title, newStatus);
        JOptionPane.showMessageDialog(this, "Expense " + newStatus.toLowerCase() + " successfully!");
        loadAllExpenses();
    }

    private void styleButton(JButton button, Color bgColor) {
        button.setFocusPainted(false);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AdminDashboard::new);
    }
}
