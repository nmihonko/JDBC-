package app;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseInitializer {
    public void createTable() {
        String sql = """
                CREATE TABLE employees(
                                    id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                    name VARCHAR(100),
                                    age INT,
                                    position VARCHAR(100),
                                    salary FLOAT
                )
                """;

        try (Connection connection = DatabaseConnector.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.executeUpdate();
            System.out.println("Table Created");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void dropTable() {
        String sql = """
                DROP TABLE employees;
                """;

        try (Connection connection = DatabaseConnector.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.executeUpdate();
            System.out.println("Table deleted.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
