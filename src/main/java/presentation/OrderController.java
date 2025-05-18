package presentation;

import businessLayer.ClientBLL;
import businessLayer.OrderBLL;
import businessLayer.ProductBLL;
import model.Bill;
import model.Client;
import model.Order;
import model.Product;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * OrderController (Presentation Layer) for managing order operations.
 * This class handles user interactions and communicates with the OrderBLL.
 */

public class OrderController {
    private final OrderView view;
    private final OrderBLL orderBLL;
    private final ClientBLL clientBLL;
    private final ProductBLL productBLL;

    /**
     * Constructor for OrderController.
     * Initializes the view and business logic layer components.
     *
     * @param view the OrderView object
     */
    public OrderController(OrderView view) {
        this.view = view;
        this.orderBLL = new OrderBLL();
        this.clientBLL = new ClientBLL();
        this.productBLL = new ProductBLL();
        initComboBoxes();
        initListeners();
    }

    /**
     * Initializes the combo boxes with client and product data.
     * This method retrieves the data from the business logic layer and populates the combo boxes.
     */
    private void initComboBoxes() {
        List<Client> clients = clientBLL.findAllClients();
        String[] clientEntries = clients.stream()
                .map(c -> c.getId() + " - " + c.getName() + " " + c.getSurname())
                .toArray(String[]::new);
        view.setClients(clientEntries);

        List<Product> products = productBLL.findAllProducts();
        String[] productEntries = products.stream()
                .map(p -> p.getId() + " - " + p.getName())
                .toArray(String[]::new);
        view.setProducts(productEntries);
    }

    /**
     * Initializes the action listeners for the buttons in the view.
     * Each button performs a specific operation related to order management.
     */

    private void initListeners() {
        view.getPlaceOrderButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int clientId = Integer.parseInt(view.getClientComboBox()
                            .getSelectedItem().toString().split(" - ")[0]);
                    int productId = Integer.parseInt(view.getProductComboBox()
                            .getSelectedItem().toString().split(" - ")[0]);
                    int quantity = Integer.parseInt(view.getQuantityField().getText());

                    Order order = new Order(0, clientId, productId, quantity);
                    orderBLL.placeOrder(order);
                    view.showMessage("Comandă plasată cu succes!");

                    // Reload combo box pentru a reflecta noul stoc
                    initComboBoxes();
                } catch (Exception ex) {
                    view.showMessage("Eroare la plasare comandă: " + ex.getMessage());
                }
            }
        });

        view.getBackButton().addActionListener(e -> {
            view.dispose();
            StartApp.main(new String[0]); // Reopen the main menu
        });
        view.getBillButton().addActionListener(e -> {
            try {
                List<Order> orders = orderBLL.findAllOrders();
                if (orders.isEmpty()) {
                    view.showMessage("Nu există comenzi.");
                    return;
                }

                for (Order o : orders) {
                    Bill.generateBill(o);
                }

                view.showMessage("Chitanțele au fost generate în folderul proiectului.");
            } catch (Exception ex) {
                ex.printStackTrace();
                view.showMessage("Eroare la generarea chitanțelor: " + ex.getMessage());
            }
        });


        view.getViewAllButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<Order> orders = orderBLL.findAllOrders();
                if (orders.isEmpty()) {
                    view.showMessage("Nu există comenzi.");
                    return;
                }

                String[] columns = {"ID", "ClientID", "ProductID", "Quantity"};
                Object[][] data = orders.stream()
                        .map(o -> new Object[]{
                                o.getId(), o.getClientId(), o.getProductId(), o.getQuantity()
                        })
                        .toArray(Object[][]::new);

                view.setTableData(data, columns);
            }
        });
    }
}
