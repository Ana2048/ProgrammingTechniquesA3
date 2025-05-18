package dataAccessLayer;

import model.Product;
import java.sql.*;

/**
 * ProductDAO (Data Access Object) for managing product data operations.
 * This class provides methods to interact with the database for product-related operations.
 */

public class ProductDAO extends AbstractDAO<Product> {

    /**
     * Finds a product by its ID.
     *
     * @param productId the ID of the product
     * @return the Product object if found, null otherwise
     */
    public int getStockForProduct(int productId) {
        String query = "SELECT stock FROM Product WHERE id = ?";
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, productId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("stock");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    /**
     * Updates the stock of a product.
     *
     * @param productId the ID of the product
     * @param newStock  the new stock value
     */
    public void updateStock(int productId, int newStock) {
        String query = "UPDATE Product SET stock = ? WHERE id = ?";
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, newStock);
            stmt.setInt(2, productId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
