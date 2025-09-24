package seu.edu.bd.paymentsystem;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

import java.io.IOException;
import java.sql.*;


public class RegistrationController {

    @FXML
    public TextField mobileField;

    @FXML
    public TextField nameField;

    @FXML
    public  PasswordField pinField;

    @FXML
    public  void loginEvent(MouseEvent event) {
        HelloApplication.change("loginController");
    }



    @FXML
    public  void registerEvent(ActionEvent event) {
         String givenname = nameField.getText();
          String givenmobile = mobileField.getText();
          String givenpin =pinField.getText();

          System.out.println(givenname+" "+givenmobile+" "+givenpin);


        try {
            // Connect to MySQL
           // Connection connection = DriverManager.getConnection(
                   // "jdbc:mysql://localhost:3306/payment", "root", "hamza3842");
            Connection connection=ConnectionSingleton.getConnection();

            // Use PreparedStatement to prevent SQL injection
            String query = "INSERT INTO users (name, mobile, pin) VALUES (?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);

            // Set values
            preparedStatement.setString(1, givenname);
            preparedStatement.setString(2, givenmobile);
            preparedStatement.setString(3, givenpin);

            // Execute
            int rowsInserted = preparedStatement.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("✅ Registration successful!");
            }
            HelloApplication.change("loginController");

            // Close resources
            preparedStatement.close();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    }

