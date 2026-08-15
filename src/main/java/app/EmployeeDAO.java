package app;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    public void selectEmployees() {
        String sql = """
                     SELECT * FROM employees;
                """;

        try (Connection connection = DatabaseConnector.getConnection()) {

            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Employees employee = new Employees();

                employee.id = resultSet.getInt("id");
                employee.name = resultSet.getString("name");
                employee.age = resultSet.getInt("age");
                employee.position = resultSet.getString("position");
                employee.salary = resultSet.getDouble("salary");

                System.out.println(employee);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void selectEmployeesById(int id) {
        String sql = """
                     SELECT * FROM employees where id = ?;
                """;

        try (Connection connection = DatabaseConnector.getConnection()) {

            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Employees employee = new Employees();

                employee.id = resultSet.getInt("id");
                employee.name = resultSet.getString("name");
                employee.age = resultSet.getInt("age");
                employee.position = resultSet.getString("position");
                employee.salary = resultSet.getDouble("salary");

                System.out.println(employee);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addEmployee(String name, int age, String position, double salary) {
        String sql = """
                INSERT INTO EMPLOYEES (name, age, position, salary)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection connection = DatabaseConnector.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            preparedStatement.setString(1, name);
            preparedStatement.setInt(2, age);
            preparedStatement.setString(3, position);
            preparedStatement.setDouble(4, salary);

            preparedStatement.executeUpdate();

            ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
            if (generatedKeys.next()) {
                int generatedKeysInt = generatedKeys.getInt(1);
                System.out.println("Generated Key is: " + generatedKeysInt);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void deleteEmployee(int id) {
        String sql = """
                DELETE FROM EMPLOYEES WHERE id = ?;
                """;

        try (Connection connection = DatabaseConnector.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, id);
            int deleted = preparedStatement.executeUpdate();

            if (deleted > 0) {
                System.out.println("Deleted Employee with id: " + id);
            } else {
                System.out.println("Employee with id " + id + " not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateEmployee(Employees employee) {
        StringBuilder sql = new StringBuilder("UPDATE employees SET ");
        List<Object> values = new ArrayList<>();

        if (employee.name != null) {
            sql.append("name = ?, ");
            values.add(employee.name);
        }

        if (employee.age != null) {
            sql.append("age = ?, ");
            values.add(employee.age);
        }

        if (employee.position != null) {
            sql.append("position = ?, ");
            values.add(employee.position);
        }

        if (employee.salary != null) {
            sql.append("salary = ?, ");
            values.add(employee.salary);
        }

        if (values.isEmpty()) {
            System.out.println("Nothing to update.");
            return;
        }

        sql.setLength(sql.length() - 2);

        sql.append(" WHERE id = ?");
        values.add(employee.id);

        try (Connection connection = DatabaseConnector.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql.toString())) {

            for (int i = 0; i < values.size(); i++) {
                preparedStatement.setObject(i + 1, values.get(i));
            }

            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}



