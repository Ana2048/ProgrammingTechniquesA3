package presentation;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * OrderView (Presentation Layer) for managing order operations.
 * This class provides the GUI for order management and user interactions.
 */
public class OrderView extends JFrame {
    private JComboBox<String> clientComboBox;
    private JComboBox<String> productComboBox;
    private JTextField quantityField;
    private JButton placeOrderButton, viewAllButton, backButton, billButonn;
    private JTable orderTable;

    /**
     * Constructor for OrderView.
     * Initializes the GUI components and layout.
     */
    public OrderView() {
        setTitle("Order Management");
        setSize(750, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("New Order"));

        clientComboBox = new JComboBox<>();
        productComboBox = new JComboBox<>();
        quantityField = new JTextField();

        inputPanel.add(new JLabel("Client:"));
        inputPanel.add(clientComboBox);
        inputPanel.add(new JLabel("Product:"));
        inputPanel.add(productComboBox);
        inputPanel.add(new JLabel("Quantity:"));
        inputPanel.add(quantityField);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        placeOrderButton = new JButton("Place Order");
        viewAllButton = new JButton("View All Orders");
        billButonn = new JButton("Generate Bill");
        backButton = new JButton("Back to Menu");

        buttonPanel.add(placeOrderButton);
        buttonPanel.add(viewAllButton);
        buttonPanel.add(billButonn);
        buttonPanel.add(backButton);

        orderTable = new JTable();
        JScrollPane tableScrollPane = new JScrollPane(orderTable);
        tableScrollPane.setPreferredSize(new Dimension(700, 250));

        mainPanel.add(inputPanel);
        mainPanel.add(buttonPanel);
        mainPanel.add(tableScrollPane);

        setContentPane(mainPanel);
    }

    // Getters
    public JComboBox<String> getClientComboBox() { return clientComboBox; }
    public JComboBox<String> getProductComboBox() { return productComboBox; }
    public JTextField getQuantityField() { return quantityField; }
    public JButton getPlaceOrderButton() { return placeOrderButton; }
    public JButton getViewAllButton() { return viewAllButton; }
    public JButton getBackButton() { return backButton; }
    public JButton getBillButton() { return billButonn; }
    public JTable getOrderTable() { return orderTable; }

    public void setTableData(Object[][] data, String[] columnNames) {
        orderTable.setModel(new DefaultTableModel(data, columnNames));
    }

    public void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }

    public void setClients(String[] clientNames) {
        clientComboBox.removeAllItems();
        for (String name : clientNames) {
            clientComboBox.addItem(name);
        }
    }

    public void setProducts(String[] productNames) {
        productComboBox.removeAllItems();
        for (String name : productNames) {
            productComboBox.addItem(name);
        }
    }
}
