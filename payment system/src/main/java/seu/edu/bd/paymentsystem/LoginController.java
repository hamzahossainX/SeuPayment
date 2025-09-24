package seu.edu.bd.paymentsystem;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.sql.*;



public class LoginController {



    @FXML
    public TextField mobileField;

    @FXML
    public PasswordField pinField;
       public static String LoginMobile;
    @FXML
    public void loginEvent(ActionEvent event) {
        String inputMobile = mobileField.getText();
        String inputPin = pinField.getText();

        System.out.println(inputMobile+" "+inputPin);
        try {
         //   Connection connection = DriverManager.getConnection(
              //  "jdbc:mysql://localhost:3306/payment", "root", "hamza3842");
            Connection connection=ConnectionSingleton.getConnection();

            String query ="SELECT *FROM users";

             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery();
            boolean found = false;

            while (resultSet.next()) {
                 String mobile = resultSet.getString("mobile");
                 String pin = resultSet.getString("pin");

                 if (inputMobile.equals(mobile) && inputPin.equals(pin)) {
                     found = true;

                     LoginMobile =mobile;

                     System.out.println("Log in Successfull");
                     Alert alert = new Alert(Alert.AlertType.INFORMATION);
                     alert.setTitle("Success");
                     alert.setHeaderText(null);
                     alert.setContentText("You have Successfully registered!");
                     alert.showAndWait();



                     HelloApplication.change("dashboard");
                     break;

                 }
             }  if(!found) {

                System.out.println("Wrong mobile And Pin");
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("Mobile or Pin Wrong");
                alert.showAndWait();
            }

        } catch (SQLException e) {
             e.printStackTrace();
        }
    }
}




