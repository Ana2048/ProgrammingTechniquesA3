package dataAccessLayer;

import model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * ClientDAO (Data Access Object) for managing client data operations.
 * This class provides methods to interact with the database for client-related operations.
 */

public class ClientDAO extends AbstractDAO<Client> {

    /**
     * Finds a client by their name.
     * @param name
     * @return
     */
    public List<Client> findByName(String name) {
        List<Client> clients = new ArrayList<>();
        String query = "SELECT * FROM Client WHERE name LIKE ?";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setString(1, name + "%");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Client c = new Client(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("surname"),
                        rs.getString("email"),
                        rs.getString("address"),
                        rs.getInt("age")
                );
                clients.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return clients;
    }


    /**
     * Checks if a client has an existing email.
     * @param email
     * @return
     */
    public boolean exists(String email) {
        String query = "SELECT COUNT(*) FROM Client WHERE email = ?";
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return rs.getInt(1) > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
