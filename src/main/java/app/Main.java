package app;

public class Main {
    static void main(String[] args) {
        EmployeeDAO employeeDAO = new EmployeeDAO();
        DatabaseInitializer databaseInitializer = new DatabaseInitializer();
        databaseInitializer.createTable();
    }
}