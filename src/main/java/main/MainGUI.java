package main;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class MainGUI extends JFrame {
    private IncomeExpenseManager manager = new IncomeExpenseManager();
    
    private final JLabel balanceLabel;
    private final JTextField nameField, categoryField, amountField;
    private final JComboBox<String> typeComboBox;
    private final JTextArea displayArea;

    public MainGUI() {
        setTitle("Income & Expense Tracker");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- Top Panel: Balance Display ---
        JPanel topPanel = new JPanel();
        balanceLabel = new JLabel("Current Balance: PHP " + manager.getBalance());
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 18));
        topPanel.add(balanceLabel);
        add(topPanel, BorderLayout.NORTH);

        // --- Center Panel: Input Fields ---
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        inputPanel.add(new JLabel("Type:"));
        typeComboBox = new JComboBox<>(new String[]{"Income", "Expense"});
        inputPanel.add(typeComboBox);

        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Category:"));
        categoryField = new JTextField();
        inputPanel.add(categoryField);

        inputPanel.add(new JLabel("Amount:"));
        amountField = new JTextField();
        inputPanel.add(amountField);

        JButton submitButton = new JButton("Submit Transaction");
        inputPanel.add(submitButton);
        
        // Save automatically on close or manual save button
        JButton saveButton = new JButton("Save Data");
        inputPanel.add(saveButton);

        // --- Bottom Panel: Data View Log ---
        displayArea = new JTextArea(15, 40);
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);
        
        JPanel centerWrapper = new JPanel(new BorderLayout());
        centerWrapper.add(inputPanel, BorderLayout.NORTH);
        centerWrapper.add(scrollPane, BorderLayout.CENTER);
        add(centerWrapper, BorderLayout.CENTER);

        // --- Event Listeners ---
        submitButton.addActionListener((ActionEvent e) -> {
            handleTransaction();
        });

        saveButton.addActionListener(e -> {
            manager.save();
            JOptionPane.showMessageDialog(this, "Data Saved Successfully!");
        });
    }

    private void handleTransaction() {
        try {
            String type = (String) typeComboBox.getSelectedItem();
            String name = nameField.getText().trim();
            String category = categoryField.getText().trim();
            double amount = Double.parseDouble(amountField.getText().trim());

            if (name.isEmpty() || category.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.");
                return;
            }

            if (type.equals("Income")) {
                manager.addIncome(name, category, amount);
            } else {
                manager.addExpense(name, category, amount);
            }

            // Save immediately just like your old CLI code did
            manager.save(); 
            
            // Refresh screen UI components
            balanceLabel.setText("Current Balance: PHP " + manager.getBalance());
            displayArea.append(String.format("%s Added: %s (%s) - PHP %.2f\n", type, name, category, amount));
            
            // Clear input fields
            nameField.setText("");
            categoryField.setText("");
            amountField.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid amount format. Please enter a number.");
        }
    }
}