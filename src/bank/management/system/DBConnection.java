package bank.management.system;

import java.sql.*;

public class DBConnection {

    Connection connection;
    Statement statement;

    public DBConnection() {
        try{
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankSystem", "root", "vikku@123");
            statement = connection.createStatement();

        }catch (Exception e){
            e.printStackTrace();
        }

    }
}
