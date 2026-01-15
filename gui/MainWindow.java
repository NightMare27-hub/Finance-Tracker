package gui;

import model.Transaction;
import manager.TransactionManager;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class MainWindow extends JFrame {
    private TransactionManager manager = new TransactionManager();
    private JTextArea transactionArea;
    private JLabel balanceLabel;

    public MainWindow() {
        setTitle("Personal Finance Tracker");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top Panel
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton addButton = new JButton("Add Transaction");
        balanceLabel = new JLabel("Balance: $0.00");
        topPanel.add(addButton);
        topPanel.add(balanceLabel);
        add(topPanel, BorderLayout.NORTH);

        // Center Area
        transactionArea = new JTextArea();
        transactionArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(transactionArea);
        add(scrollPane, BorderLayout.CENTER);

        // Add Button Action
        addButton.addActionListener(e -> {
            AddTransactionDialog dialog = new AddTransactionDialog(this);
            Transaction t = dialog.getTransaction();
            if (t != null) {
                manager.addTransaction(t);
                refresh();
            }
        });
    }

    private void refresh() {
        transactionArea.setText("");
        for (Transaction t : manager.getTransactions()) {
            transactionArea.append(t.toString() + "\n");
        }
        balanceLabel.setText("Balance: $" + String.format("%.2f", manager.calculateBalance()));
    }
}
