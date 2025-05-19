package dataAccessLayer;

import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.lang.reflect.*;
import java.sql.*;
import java.util.*;
import java.util.stream.*;
import model.*;

public class AbstractDAO<T> {
    private final Class<T> type;

    @SuppressWarnings("unchecked")
    public AbstractDAO() {
        this.type = (Class<T>) ((ParameterizedType) getClass()
                .getGenericSuperclass()).getActualTypeArguments()[0];
    }

    private String createSelectQuery(String field) {
        return "SELECT * FROM " + getTableName() + " WHERE " + field + " = ?";
    }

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

    public void insert(T t) {
        Connection connection = null;
        PreparedStatement statement = null;

        try {
            connection = ConnectionFactory.getConnection();
            Field[] fields = type.getDeclaredFields();

            String fieldNames = Arrays.stream(fields, 1, fields.length)
                    .map(Field::getName)
                    .collect(Collectors.joining(", "));

            String placeholders = IntStream.range(1, fields.length)
                    .mapToObj(i -> "?")
                    .collect(Collectors.joining(", "));

            String query = String.format("INSERT INTO %s (%s) VALUES (%s)", getTableName(), fieldNames, placeholders);
            statement = connection.prepareStatement(query);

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

    public void update(T t) {
        Connection connection = null;
        PreparedStatement statement = null;

        try {
            connection = ConnectionFactory.getConnection();
            Field[] fields = type.getDeclaredFields();

            String setClause = Arrays.stream(fields, 1, fields.length)
                    .map(f -> f.getName() + " = ?")
                    .collect(Collectors.joining(", "));

            String query = String.format("UPDATE %s SET %s WHERE id = ?", getTableName(), setClause);
            statement = connection.prepareStatement(query);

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
            return "OrderTable";
        }
        return type.getSimpleName();
    }

    private List<T> createObjects(ResultSet resultSet)
            throws SQLException, InstantiationException, IllegalAccessException, InvocationTargetException, IntrospectionException {
        List<T> list = new ArrayList<>();
        Constructor<T>[] constructors = (Constructor<T>[]) type.getDeclaredConstructors();

        Constructor<T> constructor = Arrays.stream(constructors)
                .filter(c -> c.getParameterCount() == 0)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No no-arg constructor found for " + type.getName()));

        while (resultSet.next()) {
            T instance = constructor.newInstance();

            Arrays.stream(type.getDeclaredFields()).forEach(field -> {
                try {
                    String fieldName = field.getName();
                    Object value = resultSet.getObject(fieldName);
                    PropertyDescriptor pd = new PropertyDescriptor(fieldName, type);
                    Method setter = pd.getWriteMethod();
                    setter.invoke(instance, value);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });

            list.add(instance);
        }

        return list;
    }
}
