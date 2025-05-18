package presentation;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * ProductView (Presentation Layer) for managing product operations.
 * This class provides the GUI for product management and user interactions.
 */
public class ProductView extends JFrame {
    private JTextField idField, nameField, stockField, priceField;
    private JButton addButton, saveButton, editButton, deleteButton, viewAllButton, viewOutOfStockButton, backButton;
    private JTable productTable;

    /**
     * Constructor for ProductView.
     * Initializes the GUI components and layout.
     */
    public ProductView() {
        setTitle("Product Management");
        setSize(750, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Product details"));

        idField = new JTextField();
        nameField = new JTextField();
        stockField = new JTextField();
        priceField = new JTextField();

        inputPanel.add(new JLabel("ID:"));
        inputPanel.add(idField);
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Stock:"));
        inputPanel.add(stockField);
        inputPanel.add(new JLabel("Price:"));
        inputPanel.add(priceField);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        addButton = new JButton("Add");
        editButton = new JButton("Edit");
        deleteButton = new JButton("Delete");
        viewAllButton = new JButton("View All");
        viewOutOfStockButton = new JButton("View Out of Stock");
        saveButton = new JButton("Save");
        backButton = new JButton("Back to Menu");

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(viewAllButton);
        buttonPanel.add(viewOutOfStockButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(backButton);

        productTable = new JTable();
        JScrollPane tableScrollPane = new JScrollPane(productTable);
        tableScrollPane.setPreferredSize(new Dimension(700, 250));

        mainPanel.add(inputPanel);
        mainPanel.add(buttonPanel);
        mainPanel.add(tableScrollPane);

        setContentPane(mainPanel);
    }

    // Getters
    public String getId() { return idField.getText(); }
    public String getName() { return nameField.getText(); }
    public String getStock() { return stockField.getText(); }
    public String getPrice() { return priceField.getText(); }

    public JButton getAddButton() { return addButton; }
    public JButton getEditButton() { return editButton; }
    public JButton getDeleteButton() { return deleteButton; }
    public JButton getViewAllButton() { return viewAllButton; }
    public JButton getViewOutOfStockButton() { return viewOutOfStockButton; }
    public JButton getBackButton() { return backButton; }

    public JTable getProductTable() { return productTable; }

    public void setTableData(Object[][] data, String[] columnNames) {
        productTable.setModel(new DefaultTableModel(data, columnNames));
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
    public JTextField getStockField() {
        return stockField;
    }
    public JTextField getPriceField() {
        return priceField;
    }

    public JButton getSaveButton() {
        return saveButton;
    }
}
