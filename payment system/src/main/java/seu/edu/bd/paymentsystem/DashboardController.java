package seu.edu.bd.paymentsystem;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;




public class DashboardController implements Initializable {

    @FXML
    public TextField depositAmountField;

    @FXML
    public TextField depositMobileField;

    @FXML
    public TextField withdrawAmountField;

    @FXML
    public TextField withdrawMobileField;

    @FXML
    public Label balanceLabel;

    @FXML
    public void depositEvent(ActionEvent event) {

        String depositMobile = depositMobileField.getText();
        double depositAmount = Double.parseDouble(depositAmountField.getText()); // ✅ fixed


        try {
            // Connect to MySQL
          //  Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/payment", "root", "hamza3842");
            Connection connection=ConnectionSingleton.getConnection();

            String query = "INSERT INTO trsanaction (mobile, type, amount) VALUES (?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);

            preparedStatement.setString(1, depositMobile);
            preparedStatement.setString(2, "deposit");
            preparedStatement.setDouble(3, depositAmount);
            preparedStatement.executeUpdate();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("You have Successfully Deposit" + depositAmount);
            alert.showAndWait();
            balanceupdate();
            depositMobileField.clear();
            depositAmountField.clear();

            preparedStatement.close();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

    }


    @FXML
    public void withdrawEvent(ActionEvent event) {

        String withdrawMobile = withdrawMobileField.getText();
        double withdrawAmount = Double.parseDouble(withdrawAmountField.getText());


        try (Connection connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/payment", "root", "hamza3842")) {

            String query = "INSERT INTO trsanaction (mobile, type, amount) VALUES (?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);

            preparedStatement.setString(1, withdrawMobile);
            preparedStatement.setString(2, "withdraw");
            preparedStatement.setDouble(3, withdrawAmount);

            preparedStatement.executeUpdate();
            System.out.println(" Withdraw successful!");
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("You have Successfully Withdraw " + withdrawAmount);
            alert.showAndWait();
            balanceupdate();

            preparedStatement.close();
            withdrawMobileField.clear();
            withdrawAmountField.clear();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

    }
    public double balanceupdate(){
        try{
          //  Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/payment", "root", "hamza3842");
            Connection connection=ConnectionSingleton.getConnection();

            Statement statement = connection.createStatement();
            String query= "SELECT * FROM trsanaction; ";
            ResultSet resultSet =statement.executeQuery(query);
            double balace = 0;
            while (resultSet.next()) {
                String mobile = resultSet.getString("mobile");
                String type = resultSet.getString("type");
                double amount = resultSet.getDouble("amount");

                if (mobile.equals(LoginController.LoginMobile)) {
                    if (type.equals("deposit")) {
                        balace += amount;
                    } else if (type.equals("withdraw")) {
                        balace -= amount;
                    }
                }
            }
            balanceLabel.setText(balace + "");
        }catch (SQLException e)
        {
            e.printStackTrace();
        }
        return 0;
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        balanceupdate();

    }

    @FXML
    public void transactionhistoryEvent(ActionEvent event) {

            HelloApplication.change("transaction");
    }
}


