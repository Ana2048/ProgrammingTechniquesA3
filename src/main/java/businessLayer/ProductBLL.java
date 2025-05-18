package businessLayer;

import dataAccessLayer.ProductDAO;
import model.Product;

import java.util.List;

/**
 * ProductBLL (Business Logic Layer) for managing product operations.
 * This class provides methods to interact with the ProductDAO and perform business logic.
 */

public class ProductBLL {
    private final ProductDAO productDAO;

    public ProductBLL() {
        this.productDAO = new ProductDAO();
    }
    /**
     * Finds a product by its ID.
     *
     * @param id the ID of the product
     * @return the Product object if found, null otherwise
     */

    public Product findProductById(int id) {
        return productDAO.findById(id);
    }
    /**
     * Finds all products.
     *
     * @return a list of all products
     */

    public List<Product> findAllProducts() {
        return productDAO.findAll();
    }

    /**
     * Inserts a new product.
     * @param product
     */

    public void insertProduct(Product product) {
        validateProduct(product);
        productDAO.insert(product);
    }
    /**
     * Updates an existing product.
     *
     * @param product the Product object to be updated
     * @throws IllegalArgumentException if the product does not exist
     */

    public void updateProduct(Product product) {
        validateProduct(product);
        productDAO.update(product);
    }

    /**
     * Deletes a product by its ID.
     *
     * @param id the ID of the product to be deleted
     * @throws IllegalArgumentException if the product does not exist
     */
    public void deleteProduct(int id) {
        productDAO.delete(id);
    }

    /**
     * Gets the stock for a specific product.
     *
     * @param productId the ID of the product
     * @return the stock of the product
     */
    public int getStockForProduct(int productId) {
        return productDAO.getStockForProduct(productId);
    }

    /**
     * Updates the stock for a specific product.
     *
     * @param productId the ID of the product
     * @param newStock  the new stock value
     * @throws IllegalArgumentException if the new stock is negative
     */

    public void updateStock(int productId, int newStock) {
        if (newStock < 0)
            throw new IllegalArgumentException("Stocul nu poate fi negativ.");
        productDAO.updateStock(productId, newStock);
    }

    /**
     * Validates the product information.
     *
     * @param product the Product object to validate
     * @throws IllegalArgumentException if any validation fails
     */
    private void validateProduct(Product product) {
        if (product.getName() == null || product.getName().isBlank())
            throw new IllegalArgumentException("Numele produsului nu poate fi gol.");
        if (product.getStock() < 0)
            throw new IllegalArgumentException("Stocul trebuie să fie >= 0.");
        if (product.getPrice() < 0)
            throw new IllegalArgumentException("Prețul trebuie să fie >= 0.");
    }
    public List<Product> findOutOfStockProducts() {
        return findAllProducts().stream()
                .filter(p -> p.getStock() == 0)
                .toList();
    }

}
