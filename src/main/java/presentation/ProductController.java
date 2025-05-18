package presentation;

import businessLayer.ProductBLL;
import model.Client;
import model.Product;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * ProductController (Presentation Layer) for managing product operations.
 * This class handles user interactions and communicates with the ProductBLL.
 */

public class ProductController {
    private final ProductView view;
    private final ProductBLL productBLL;

    /**
     * Constructor for ProductController.
     * Initializes the view and business logic layer components.
     *
     * @param view the ProductView object
     */
    public ProductController(ProductView view) {
        this.view = view;
        this.productBLL = new ProductBLL();
        initListeners();
    }

    /**
     * Initializes the action listeners for the buttons in the view.
     * Each button performs a specific operation related to product management.
     */

    private void initListeners() {
        view.getAddButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Product product = new Product(
                            0, // ID generat automat
                            view.getName(),
                            Integer.parseInt(view.getStock()),
                            Double.parseDouble(view.getPrice())
                    );
                    productBLL.insertProduct(product);
                    view.showMessage("Produs adăugat cu succes.");
                } catch (Exception ex) {
                    view.showMessage("Eroare la adăugare: " + ex.getMessage());
                }
            }
        });

        view.getBackButton().addActionListener(e -> view.dispose());

        view.getSaveButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Product product = new Product(
                            Integer.parseInt(view.getId()),
                            view.getName(),
                            Integer.parseInt(view.getStock()),
                            Double.parseDouble(view.getPrice())
                    );
                    productBLL.updateProduct(product);
                    view.showMessage("Produs salvat cu succes.");
                } catch (Exception ex) {
                    view.showMessage("Eroare la salvare: " + ex.getMessage());
                }
            }
        });
        view.getEditButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String input = JOptionPane.showInputDialog(view, "Introduceți ID-ul produsului de editat:");
                    if (input == null || input.isBlank()) return;

                    int id = Integer.parseInt(input);
                    Product product = productBLL.findProductById(id);

                    if (product == null) {
                        view.showMessage("Produsul nu a fost găsit.");
                        return;
                    }

                    // Populează câmpurile pentru editare
                    view.getIdField().setText(String.valueOf(product.getId()));
                    view.getNameField().setText(product.getName());
                    view.getStockField().setText(String.valueOf(product.getStock()));
                    view.getPriceField().setText(String.valueOf(product.getPrice()));
                } catch (Exception ex) {
                    view.showMessage("Eroare la editare: " + ex.getMessage());
                }
            }

        });

        view.getDeleteButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(view.getId());
                    productBLL.deleteProduct(id);
                    view.showMessage("Produs șters cu succes.");
                } catch (Exception ex) {
                    view.showMessage("Eroare la ștergere: " + ex.getMessage());
                }
            }
        });

        view.getViewAllButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<Product> products = productBLL.findAllProducts();
                if (products.isEmpty()) {
                    view.showMessage("Nu există produse.");
                    return;
                }

                String[] columns = {"ID", "Name", "Stock", "Price"};
                Object[][] data = products.stream()
                        .map(p -> new Object[]{
                                p.getId(), p.getName(), p.getStock(), p.getPrice()
                        })
                        .toArray(Object[][]::new);

                view.setTableData(data, columns);
            }
        });

        view.getViewOutOfStockButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<Product> outOfStockProducts = productBLL.findOutOfStockProducts();
                if (outOfStockProducts.isEmpty()) {
                    view.showMessage("Nu există produse fără stoc.");
                    return;
                }

                String[] columns = {"ID", "Name", "Stock", "Price"};
                Object[][] data = outOfStockProducts.stream()
                        .map(p -> new Object[]{
                                p.getId(), p.getName(), p.getStock(), p.getPrice()
                        })
                        .toArray(Object[][]::new);

                view.setTableData(data, columns);
            }
        });
    }
}
