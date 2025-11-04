package system;


import java.awt.*;
import java.io.File;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class AddExpenseFrame extends JFrame {

    private JTextField titleField, amountField;
    private JLabel proofLabel;
    private File selectedFile;
    private String username;

    public AddExpenseFrame(String username) {
        this.username = username;

        setTitle("Add New Expense");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 15));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel lblTitle = new JLabel("Expense Title:");
        titleField = new JTextField();

        JLabel lblAmount = new JLabel("Amount (₹):");
        amountField = new JTextField();

        JButton uploadBtn = new JButton("Upload Proof Image");
        proofLabel = new JLabel("No file chosen");
        uploadBtn.addActionListener(e -> chooseFile());

        JButton submitBtn = new JButton("Submit");
        styleButton(submitBtn, new Color(60, 179, 113));
        submitBtn.addActionListener(e -> saveExpense());

        panel.add(lblTitle);
        panel.add(titleField);
        panel.add(lblAmount);
        panel.add(amountField);
        panel.add(uploadBtn);
        panel.add(proofLabel);
        panel.add(submitBtn);

        add(panel);
        setVisible(true);
    }

    private void chooseFile() {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            selectedFile = fileChooser.getSelectedFile();
            proofLabel.setText(selectedFile.getName());
        }
    }

    private void saveExpense() {
        String title = titleField.getText().trim();
        String amount = amountField.getText().trim();
        String proof = selectedFile != null ? selectedFile.getName() : "N/A";

        if (title.isEmpty() || amount.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all details!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String date = LocalDate.now().toString();
        ExpenseDataHandler.saveExpense(username, date, title, amount, proof, "Pending");

        JOptionPane.showMessageDialog(this, "Expense submitted for admin approval!");
        dispose();
    }

    private void styleButton(JButton button, Color color) {
        button.setFocusPainted(false);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AddExpenseFrame("emp1"));
    }
}
