package model;

import dataAccessLayer.ClientDAO;
import dataAccessLayer.ProductDAO;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Bill {

    private final int id;
    private final String clientName;
    private final String productName;
    private final int quantity;
    private final double totalPrice;

    // Constructor
    public Bill(int id, String clientName, String productName, int quantity, double totalPrice) {
        this.id = id;
        this.clientName = clientName;
        this.productName = productName;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
    }

    // Getters (pentru log insert)
    public int id() { return id; }
    public String clientName() { return clientName; }
    public String productName() { return productName; }
    public int quantity() { return quantity; }
    public double totalPrice() { return totalPrice; }

    public static void generateBill(Order order) {
        ClientDAO clientDAO = new ClientDAO();
        ProductDAO productDAO = new ProductDAO();

        // Obținem clientul și produsul asociat
        Client client = clientDAO.findById(order.getClientId());
        Product product = productDAO.findById(order.getProductId());

        if (client == null || product == null) {
            System.err.println("Eroare: clientul sau produsul nu a fost găsit pentru comanda ID " + order.getId());
            return;
        }

        double total = product.getPrice() * order.getQuantity();

        String fileName = "bill_order_" + order.getId() + ".txt";

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println("===== CHITANȚĂ =====");
            writer.println("Comanda #" + order.getId());
            writer.println();
            writer.println("Client: " + client.getName() + " " + client.getSurname());
            writer.println("Produs: " + product.getName());
            writer.println("Cantitate: " + order.getQuantity());
            writer.println("Preț unitar: " + product.getPrice() + " RON");
            writer.println("---------------------------");
            writer.printf("TOTAL: %.2f RON\n", total);
            writer.println("===========================");
        } catch (IOException e) {
            System.err.println("Eroare la scrierea chitantei: " + e.getMessage());
        }
    }
}
