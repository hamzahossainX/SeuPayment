package seu.edu.bd.paymentsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionSingleton {

     private  static  final String DB_HOST ="localhost";
    private  static  final String DB_PORT ="3306";
    private  static  final String DB_USER ="root";
    private  static  final String DB_PASSWORD ="hamza3842";
    private  static  final String DB_NAME="payment";
    private  static  final String DB_URL ="jdbc:mysql://"+DB_HOST+":"+DB_PORT+"/"+DB_NAME;

    private static Connection connection;



    private  ConnectionSingleton(){
        try{
             connection = DriverManager.getConnection(DB_URL,DB_USER,DB_PASSWORD);

        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    public static Connection getConnection() {
        if (connection == null) {
            new ConnectionSingleton(); // initializes connection
        }
        return connection;
    }



}
