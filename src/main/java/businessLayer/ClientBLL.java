package businessLayer;

import dataAccessLayer.ClientDAO;
import model.Client;
import java.util.Comparator;

import java.util.List;
/**
 * ClientBLL (Business Logic Layer) for managing client operations.
 * This class provides methods to interact with the ClientDAO and perform business logic.
 */

public class ClientBLL {
    private final ClientDAO clientDAO;

    public ClientBLL() {
        this.clientDAO = new ClientDAO();
    }
    /**
     * Finds a client by their ID.
     *
     * @param id the ID of the client
     * @return the Client object if found, null otherwise
     */

    public Client findClientById(int id) {
        return clientDAO.findById(id);
    }
    /**
     * Finds all clients.
     *
     * @return a list of all clients
     */

    public List<Client> findAllClients() {
        return clientDAO.findAll();
    }
    /**
     * Finds clients by their name.
     *
     * @param name the name of the client
     * @return a list of clients with the specified name
     */

    public List<Client> findClientsByName(String name) {
        return clientDAO.findByName(name);
    }



    public void insertClient(Client client) {
        validateClient(client);
        if (clientDAO.exists(client.getEmail())) {
            throw new IllegalArgumentException("Email-ul este deja folosit.");
        }
        clientDAO.insert(client);
    }
    /**
     * Updates an existing client.
     *
     * @param client the Client object with updated information
     */

    public void updateClient(Client client) {
        validateClient(client);
        clientDAO.update(client);
    }
    /**
     * Deletes a client by their ID.
     *
     * @param id the ID of the client to delete
     */

    public void deleteClient(int id) {
        clientDAO.delete(id);
    }

    /**
     * Validates the client information.
     *
     * @param client the Client object to validate
     * @throws IllegalArgumentException if any validation fails
     */
    private void validateClient(Client client) {
        if (client.getName() == null || client.getName().isBlank())
            throw new IllegalArgumentException("Numele nu poate fi gol.");
        if (client.getSurname() == null || client.getSurname().isBlank())
            throw new IllegalArgumentException("Prenumele nu poate fi gol.");
        if (client.getAge() < 0)
            throw new IllegalArgumentException("Vârsta trebuie să fie pozitivă.");
        if (client.getEmail() == null || client.getEmail().isBlank())
            throw new IllegalArgumentException("Email-ul nu poate fi gol.");
    }
    public List<Client> getClientsSortedByAgeDesc() {
        return findAllClients().stream()
                .sorted((c1, c2) -> Integer.compare(c2.getAge(), c1.getAge()))
                .toList();
    }

}

