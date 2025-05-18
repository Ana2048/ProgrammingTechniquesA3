package presentation;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Modernized ClientView with styling and layout improvements.
 */
public class ClientView extends JFrame {
    private JTextField idField, nameField, surnameField, emailField, addressField, ageField;
    private JButton addButton,saveButton, editButton, deleteButton, viewAllButton, sortByAgeButton, backButton;
    private JTable clientTable;

    public ClientView() {
        setTitle("Client Management");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setIconImage(new ImageIcon("resources/icon.png").getImage()); // opțional

        // Stil global
        UIManager.put("Label.font", new Font("Segoe UI", Font.PLAIN, 14));
        UIManager.put("Button.font", new Font("Segoe UI", Font.BOLD, 14));
        UIManager.put("TextField.font", new Font("Segoe UI", Font.PLAIN, 14));
        UIManager.put("Table.font", new Font("Segoe UI", Font.PLAIN, 13));

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(Color.WHITE);

        // === Input Panel ===
        JPanel inputPanel = new JPanel(new GridLayout(6, 2, 10, 8));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Client Details"));
        inputPanel.setBackground(Color.WHITE);

        idField = new JTextField();
        nameField = new JTextField();
        surnameField = new JTextField();
        emailField = new JTextField();
        addressField = new JTextField();
        ageField = new JTextField();

        inputPanel.add(new JLabel("ID:"));
        inputPanel.add(idField);
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Surname:"));
        inputPanel.add(surnameField);
        inputPanel.add(new JLabel("Email:"));
        inputPanel.add(emailField);
        inputPanel.add(new JLabel("Address:"));
        inputPanel.add(addressField);
        inputPanel.add(new JLabel("Age:"));
        inputPanel.add(ageField);

        // === Button Panel ===
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(Color.WHITE);

        addButton = styledButton("Add", new Color(0x20C997), Color.BLACK);
        editButton = styledButton("Edit", new Color(0x20C997), Color.BLACK);
        deleteButton = styledButton("Delete", new Color(0x20C997), Color.BLACK);
        viewAllButton = styledButton("View All", new Color(0x20C997), Color.BLACK);
        sortByAgeButton = styledButton("Sort by Age ↓", new Color(0x20C997), Color.BLACK);
        backButton = styledButton("Back to Menu", new Color(0x20C997), Color.BLACK);
        saveButton = styledButton("Save", new Color(0x20C997), Color.BLACK);
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(viewAllButton);
        buttonPanel.add(sortByAgeButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(backButton);

        // === Table Panel ===
        clientTable = new JTable();
        JScrollPane tableScrollPane = new JScrollPane(clientTable);
        tableScrollPane.setPreferredSize(new Dimension(850, 250));

        // === Layout ===
        mainPanel.add(inputPanel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(buttonPanel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(tableScrollPane);

        setContentPane(mainPanel);
    }

    // Helper pentru butoane colorate
    private JButton styledButton(String text, Color bg, Color fg) {
        JButton button = new JButton(text);
        button.setBackground(bg);
        button.setForeground(fg);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        return button;
    }

    // Getters
    public String getId() { return idField.getText(); }
    public String getName() { return nameField.getText(); }
    public String getSurname() { return surnameField.getText(); }
    public String getEmail() { return emailField.getText(); }
    public String getAddress() { return addressField.getText(); }
    public String getAge() { return ageField.getText(); }

    public JButton getAddButton() { return addButton; }
    public JButton getEditButton() { return editButton; }
    public JButton getDeleteButton() { return deleteButton; }
    public JButton getViewAllButton() { return viewAllButton; }
    public JButton getSortByAgeButton() { return sortByAgeButton; }
    public JButton getBackButton() { return backButton; }
    public JButton getSaveButton() { return saveButton; }

    public JTable getClientTable() { return clientTable; }

    public void setTableData(Object[][] data, String[] columnNames) {
        clientTable.setModel(new DefaultTableModel(data, columnNames));
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    public JTextField getIdField() {
        return idField;
    }
    public JTextField getNameField() {
        return nameField;
    }
    public JTextField getSurnameField() {
        return surnameField;
    }
    public JTextField getEmailField() {
        return emailField;
    }
    public JTextField getAddressField() {
        return addressField;
    }
    public JTextField getAgeField() {
        return ageField;
    }


}
