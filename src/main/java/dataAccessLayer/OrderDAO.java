package dataAccessLayer;

import model.Order;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * OrderDAO (Data Access Object) for managing order data operations.
 * This class provides methods to interact with the database for order-related operations.
 */

public class OrderDAO extends AbstractDAO<Order> {

    /**
     * Finds an order by its ID.
     *
     * @param clientId the ID of the order
     * @return the Order object if found, null otherwise
     */
    public List<Order> findByClientId(int clientId) {
        List<Order> orders = new ArrayList<>();
        String query = "SELECT * FROM OrderTable WHERE clientId = ?";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, clientId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Order o = new Order(
                        rs.getInt("id"),
                        rs.getInt("clientId"),
                        rs.getInt("productId"),
                        rs.getInt("quantity")
                );
                orders.add(o);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orders;
    }

    /**
     * Counts the number of orders for a specific product.
     * @param productId
     * @return
     */
    public int countOrdersForProduct(int productId) {
        String query = "SELECT COUNT(*) FROM OrderTable WHERE productId = ?";
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, productId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return rs.getInt(1);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }
}
