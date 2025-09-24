module seu.edu.bd.paymentsystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires com.google.protobuf;


    opens seu.edu.bd.paymentsystem to javafx.fxml;
    exports seu.edu.bd.paymentsystem;
}