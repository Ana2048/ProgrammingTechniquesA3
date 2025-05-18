package presentation;

import businessLayer.ClientBLL;
import model.Client;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * ClientController (Presentation Layer) for managing client operations.
 * This class handles user interactions and communicates with the ClientBLL.
 */

public class ClientController {
    private final ClientView view;
    private final ClientBLL clientBLL;

    public ClientController(ClientView view) {
        this.view = view;
        this.clientBLL = new ClientBLL();
        initListeners();
    }

    /**
     * Initializes the action listeners for the buttons in the view.
     * Each button performs a specific operation related to client management.
     */
    private void initListeners() {
        view.getAddButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Client client = new Client(
                            0, // ID auto-generat în DB
                            view.getName(),
                            view.getSurname(),
                            view.getEmail(),
                            view.getAddress(),
                            Integer.parseInt(view.getAge())
                    );
                    clientBLL.insertClient(client);
                    view.showMessage("Client adăugat cu succes.");
                } catch (Exception ex) {
                    view.showMessage("Eroare: " + ex.getMessage());
                }
            }
        });
        view.getBackButton().addActionListener(e -> view.dispose());

        view.getEditButton().addActionListener(e -> {
            try {
                String input = JOptionPane.showInputDialog(view, "Introduceți ID-ul clientului pe care doriți să-l editați:");
                if (input == null || input.isBlank()) return;

                int id = Integer.parseInt(input);
                Client client = clientBLL.findClientById(id);

                if (client == null) {
                    view.showMessage("Clientul nu a fost găsit.");
                    return;
                }

                // Populează câmpurile pentru editare
                view.getIdField().setText(String.valueOf(client.getId()));
                view.getNameField().setText(client.getName());
                view.getSurnameField().setText(client.getSurname());
                view.getEmailField().setText(client.getEmail());
                view.getAddressField().setText(client.getAddress());
                view.getAgeField().setText(String.valueOf(client.getAge()));

                view.showMessage("Acum apăsați butonul de salvare pentru a salva modificările.");

            } catch (NumberFormatException ex) {
                view.showMessage("Invalid ID ");
            } catch (Exception ex) {
                view.showMessage("Eroare: " + ex.getMessage());
            }
        });

        view.getSaveButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Client client = new Client(
                            Integer.parseInt(view.getId()),
                            view.getName(),
                            view.getSurname(),
                            view.getEmail(),
                            view.getAddress(),
                            Integer.parseInt(view.getAge())
                    );
                    clientBLL.updateClient(client);
                    view.showMessage("Client modificat cu succes.");
                } catch (Exception ex) {
                    view.showMessage("Eroare: " + ex.getMessage());
                }
            }
        });


        view.getDeleteButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(view.getId());
                    clientBLL.deleteClient(id);
                    view.showMessage("Client șters cu succes.");
                } catch (Exception ex) {
                    view.showMessage("Eroare: " + ex.getMessage());
                }
            }
        });

        view.getViewAllButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<Client> clients = clientBLL.findAllClients();
                if (clients.isEmpty()) {
                    view.showMessage("Nu există clienți.");
                    return;
                }

                String[] columns = {"ID", "Name", "Surname", "Email", "Address", "Age"};
                Object[][] data = clients.stream()
                        .map(c -> new Object[]{
                                c.getId(), c.getName(), c.getSurname(),
                                c.getEmail(), c.getAddress(), c.getAge()
                        })
                        .toArray(Object[][]::new);

                view.setTableData(data, columns);
            }
        });

        view.getSortByAgeButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<Client> clients = clientBLL.getClientsSortedByAgeDesc();
                if (clients.isEmpty()) {
                    view.showMessage("Nu există clienți.");
                    return;
                }

                String[] columns = {"ID", "Name", "Surname", "Email", "Address", "Age"};
                Object[][] data = clients.stream()
                        .map(c -> new Object[]{
                                c.getId(), c.getName(), c.getSurname(),
                                c.getEmail(), c.getAddress(), c.getAge()
                        })
                        .toArray(Object[][]::new);

                view.setTableData(data, columns);
            }
        });
    }
}
