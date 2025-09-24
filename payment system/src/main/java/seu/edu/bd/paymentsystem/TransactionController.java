package seu.edu.bd.paymentsystem;

import com.google.protobuf.StringValue;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;

import java.net.URL;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ResourceBundle;

public class TransactionController implements Initializable {

    @FXML
    public TableColumn<Transaction, Number> amontColoum;

    @FXML
    public  Label balanceLabel;

    @FXML
    public  TableColumn<Transaction, String> mobileColoum;

    @FXML
    public  TextField searchField;

    @FXML
    public  TableView<Transaction> tranaxtionTable;

    @FXML
    public TableColumn<Transaction,String> typeColoum;
    @FXML
    ObservableList<Transaction>transactionObservableList;

    @FXML
         public  void backEvent(ActionEvent event) {
         HelloApplication.change("dashboard");

    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        mobileColoum.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getMobile()));
        typeColoum.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getType()));
        amontColoum.setCellValueFactory(cell-> new SimpleDoubleProperty(cell.getValue().getAmount()));

        transactionObservableList = FXCollections.observableArrayList();
        getLsit();
        tranaxtionTable.setItems(transactionObservableList);







    }
    public double getLsit(){
        try{
            transactionObservableList.clear();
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
                      transactionObservableList.add(new Transaction(mobile,type,amount));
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

    @FXML
    void searchEvent(KeyEvent event) {
          String search = searchField.getText();
          System.out.println(search);
          ObservableList<Transaction> filterlist = FXCollections.observableArrayList();
          for(Transaction transaction : transactionObservableList)
          {
              if(transaction.getMobile().startsWith(search)
              || transaction.getType().toLowerCase().contains(search.toLowerCase())){
                   filterlist.add(transaction);
              }
          }
          tranaxtionTable.setItems(filterlist);

    }


}

