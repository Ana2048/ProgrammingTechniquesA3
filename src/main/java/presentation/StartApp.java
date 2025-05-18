package presentation;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * StartApp (Presentation Layer) for launching the Warehouse Orders Management application.
 * This class initializes the main frame and buttons for navigating to different views.
 */

public class StartApp {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Warehouse Orders Management");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JButton clientButton = new JButton("Clients");
        JButton productButton = new JButton("Products");
        JButton orderButton = new JButton("Orders");

        JPanel panel = new JPanel();
        panel.add(clientButton);
        panel.add(productButton);
        panel.add(orderButton);

        frame.add(panel);
        frame.setVisible(true);

        // Launch views on button click
        clientButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ClientView view = new ClientView();
                new ClientController(view);
                view.setVisible(true);
            }
        });

        productButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ProductView view = new ProductView();
                new ProductController(view);
                view.setVisible(true);
            }
        });

        orderButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                OrderView view = new OrderView();
                new OrderController(view);
                view.setVisible(true);
            }
        });
    }
}
