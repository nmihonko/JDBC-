package app;

import org.postgresql.ds.PGSimpleDataSource;

import javax.sql.DataSource;

public class DatabaseConnector {
    String url = "jdbc:postgresql://localhost:5432/mydatabase";
    String username = "root";
    String password = "password";

    PGSimpleDataSource dataSource = new PGSimpleDataSource();
}
