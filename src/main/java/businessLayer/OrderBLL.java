package businessLayer;

import dataAccessLayer.ClientDAO;
import dataAccessLayer.OrderDAO;
import dataAccessLayer.ProductDAO;
import dataAccessLayer.ConnectionFactory;
import model.Bill;
import model.Client;
import model.Order;
import model.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

/**
 * OrderBLL (Business Logic Layer) for managing order operations.
 * This class provides methods to interact with the OrderDAO and perform business logic.
 */
public class OrderBLL {
    private final OrderDAO orderDAO;
    private final ProductDAO productDAO;
    private final ClientDAO clientDAO;

    public OrderBLL() {
        this.orderDAO = new OrderDAO();
        this.productDAO = new ProductDAO();
        this.clientDAO = new ClientDAO();
    }

    /**
     * Finds all orders.
     *
     * @return a list of all orders
     */
    public List<Order> findAllOrders() {
        return orderDAO.findAll();
    }

    public Order findOrderById(int id) {
        return orderDAO.findById(id);
    }

    /**
     * Places an order: validates entities, updates stock, logs bill and generates .txt receipt.
     *
     * @param order the Order object to be placed
     */
    public void placeOrder(Order order) {
        Client client = clientDAO.findById(order.getClientId());
        if (client == null)
            throw new IllegalArgumentException("Clientul nu există.");

        Product product = productDAO.findById(order.getProductId());
        if (product == null)
            throw new IllegalArgumentException("Produsul nu există.");

        int currentStock = productDAO.getStockForProduct(order.getProductId());
        if (currentStock < order.getQuantity())
            throw new IllegalArgumentException("Stoc insuficient pentru produsul " + product.getName());

        // Insert order
        orderDAO.insert(order);

        // Update stock
        int newStock = currentStock - order.getQuantity();
        productDAO.updateStock(order.getProductId(), newStock);

        // Log + generate bill
        double totalPrice = order.getQuantity() * product.getPrice();
        Bill bill = new Bill(
                order.getId(),
                client.getName() + " " + client.getSurname(),
                product.getName(),
                order.getQuantity(),
                totalPrice
        );

        insertBillIntoLog(bill);
        Bill.generateBill(order); // <--- se generează fișier .txt cu chitanța
    }

    /**
     * Inserts a bill into the Log table.
     * @param bill the Bill object to be inserted
     */
    private void insertBillIntoLog(Bill bill) {
        String query = "INSERT INTO Log (id, clientName, productName, quantity, totalPrice) VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, bill.id());
            stmt.setString(2, bill.clientName());
            stmt.setString(3, bill.productName());
            stmt.setInt(4, bill.quantity());
            stmt.setDouble(5, bill.totalPrice());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
