package gui;

import model.Transaction;

import javax.swing.*;
import java.time.LocalDate;

public class AddTransactionDialog extends JDialog {
    private Transaction transaction;

    public AddTransactionDialog(JFrame parent) {
        super(parent, "Add Transaction", true);
        setSize(300, 200);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        JComboBox<String> typeBox = new JComboBox<>(new String[]{"income", "expense"});
        JTextField categoryField = new JTextField();
        JTextField amountField = new JTextField();

        add(new JLabel("Type:"));
        add(typeBox);
        add(new JLabel("Category:"));
        add(categoryField);
        add(new JLabel("Amount:"));
        add(amountField);

        JButton addButton = new JButton("Add");
        addButton.addActionListener(e -> {
            try {
                String type = (String) typeBox.getSelectedItem();
                String category = categoryField.getText();
                double amount = Double.parseDouble(amountField.getText());
                transaction = new Transaction(type, category, amount, LocalDate.now());
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input");
            }
        });

        add(addButton);
        setLocationRelativeTo(parent);
        setVisible(true);
    }

    public Transaction getTransaction() {
        return transaction;
    }
}
