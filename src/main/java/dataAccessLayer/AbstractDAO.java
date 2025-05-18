package dataAccessLayer;

import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.lang.reflect.*;
import java.sql.*;
import java.util.*;
import model.*;

/**
 * AbstractDAO is a generic class that provides basic CRUD operations for any entity type.
 * It uses reflection to dynamically create SQL queries and map results to Java objects.
 *
 * @param <T> the type of the entity
 */

public class AbstractDAO<T> {
    private final Class<T> type;

    @SuppressWarnings("unchecked")
    public AbstractDAO() {
        this.type = (Class<T>) ((ParameterizedType) getClass()
                .getGenericSuperclass()).getActualTypeArguments()[0];
    }
    /**
     * Creates a SQL SELECT query based on the provided field name.
     *
     * @param field the field name to filter by
     * @return the SQL SELECT query string
     */

    private String createSelectQuery(String field) {
        return "SELECT * FROM " + getTableName() + " WHERE " + field + " = ?";
    }

    /**
     * Finds an entity by its ID.
     *
     * @param id the ID of the entity
     * @return the entity if found, null otherwise
     */
    public T findById(int id) {
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        T instance = null;

        try {
            connection = ConnectionFactory.getConnection();
            String query = createSelectQuery("id");
            statement = connection.prepareStatement(query);
            statement.setInt(1, id);
            resultSet = statement.executeQuery();

            List<T> result = createObjects(resultSet);
            if (!result.isEmpty())
                instance = result.get(0);

        } catch (SQLException | IllegalAccessException | InstantiationException | InvocationTargetException |
                 IntrospectionException e) {
            e.printStackTrace();
        } finally {
            ConnectionFactory.close(resultSet);
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }

        return instance;
    }

    /**
     * Finds all entities of the specified type.
     * @return
     */
    public List<T> findAll() {
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        List<T> list = new ArrayList<>();

        try {
            connection = ConnectionFactory.getConnection();
            String query = "SELECT * FROM " + getTableName();
            statement = connection.prepareStatement(query);
            resultSet = statement.executeQuery();

            list = createObjects(resultSet);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionFactory.close(resultSet);
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }

        return list;
    }

    /**
     * Inserts a new entity into the database.
     * @param t
     */
    public void insert(T t) {
        Connection connection = null;
        PreparedStatement statement = null;

        try {
            connection = ConnectionFactory.getConnection();
            Field[] fields = type.getDeclaredFields();

            StringBuilder query = new StringBuilder("INSERT INTO ");
            query.append(getTableName()).append(" (");

            for (int i = 1; i < fields.length; i++) {
                query.append(fields[i].getName());
                if (i < fields.length - 1) query.append(", ");
            }

            query.append(") VALUES (");
            for (int i = 1; i < fields.length; i++) {
                query.append("?");
                if (i < fields.length - 1) query.append(", ");
            }
            query.append(")");

            statement = connection.prepareStatement(query.toString());

            for (int i = 1; i < fields.length; i++) {
                fields[i].setAccessible(true);
                statement.setObject(i, fields[i].get(t));
            }

            statement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }
    }
    /**
     * Updates an existing entity in the database.
     * @param t
     */

    public void update(T t) {
        Connection connection = null;
        PreparedStatement statement = null;

        try {
            connection = ConnectionFactory.getConnection();
            Field[] fields = type.getDeclaredFields();

            StringBuilder query = new StringBuilder("UPDATE ");
            query.append(getTableName()).append(" SET ");

            for (int i = 1; i < fields.length; i++) {
                query.append(fields[i].getName()).append(" = ?");
                if (i < fields.length - 1) query.append(", ");
            }

            query.append(" WHERE id = ?");

            statement = connection.prepareStatement(query.toString());

            for (int i = 1; i < fields.length; i++) {
                fields[i].setAccessible(true);
                statement.setObject(i, fields[i].get(t));
            }

            fields[0].setAccessible(true);
            statement.setObject(fields.length, fields[0].get(t));

            statement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }
    }

    /**
     * Deletes an entity from the database by its ID.
     * @param id
     */
    public void delete(int id) {
        Connection connection = null;
        PreparedStatement statement = null;

        try {
            connection = ConnectionFactory.getConnection();
            String query = "DELETE FROM " + getTableName() + " WHERE id = ?";
            statement = connection.prepareStatement(query);
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }
    }

    private String getTableName() {
        if (type.getSimpleName().equals("Order")) {
            return "OrderTable"; // ← aici setezi corect numele real
        }
        return type.getSimpleName();
    }

    /**
     * Creates a list of objects from the ResultSet.
     *
     * @param resultSet the ResultSet to process
     * @return a list of objects of type T
     */
    private List<T> createObjects(ResultSet resultSet)
            throws SQLException, InstantiationException, IllegalAccessException, InvocationTargetException, IntrospectionException {
        List<T> list = new ArrayList<>();
        Constructor<T>[] constructors = (Constructor<T>[]) type.getDeclaredConstructors();
        Constructor<T> constructor = null;

        for (Constructor<T> c : constructors) {
            if (c.getParameterCount() == 0) {
                constructor = c;
                break;
            }
        }

        if (constructor == null)
            throw new RuntimeException("No no-arg constructor found for " + type.getName());

        while (resultSet.next()) {
            T instance = constructor.newInstance();
            for (Field field : type.getDeclaredFields()) {
                String fieldName = field.getName();
                Object value = resultSet.getObject(fieldName);

                PropertyDescriptor pd = new PropertyDescriptor(fieldName, type);
                Method setter = pd.getWriteMethod();
                setter.invoke(instance, value);
            }
            list.add(instance);
        }

        return list;
    }
}
