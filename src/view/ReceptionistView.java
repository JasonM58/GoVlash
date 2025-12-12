package view;

import controller.UserController;
import dataaccess.TransactionDA;
import dataaccess.UserDA;
import model.Transaction;
import model.User;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ReceptionistView extends MainView {
    private TransactionDA tDA = new TransactionDA();
    private UserDA uDA = new UserDA();

    public ReceptionistView(Stage stage) { super(stage); }

    @Override
    public void show() {
        BorderPane root = new BorderPane();
        
        // Table Pending Transactions
        TableView<Transaction> table = new TableView<>();
        table.getColumns().add(col("ID", "transactionID"));
        table.getColumns().add(col("Customer", "customerName"));
        table.getColumns().add(col("Service", "serviceName"));
        table.getColumns().add(col("Status", "transactionStatus"));
        
        // Fetch Data
        table.setItems(FXCollections.observableArrayList(tDA.getTransactionsByStatus("Pending")));
        table.setPlaceholder(new Label("No Pending Transactions")); // Activity Diagram: Empty Message

        // Form Assign
        ComboBox<User> cbStaff = new ComboBox<>();
        cbStaff.setItems(FXCollections.observableArrayList(uDA.getUsersByRole("Laundry Staff")));
        
        Button btnAssign = new Button("Assign to Staff");
        
        btnAssign.setOnAction(e -> {
            Transaction selected = table.getSelectionModel().getSelectedItem();
            User staff = cbStaff.getValue();
            
            if(selected == null) {
                showAlert("Error", "Select a transaction first");
            } else if (staff == null) {
                showAlert("Error", "Select a laundry staff");
            } else {
                // Proses Assign
                tDA.assignOrder(selected.getTransactionID(), UserController.currentUser.getUserID(), staff.getUserID());
                showAlert("Success", "Order assigned successfully!");
                // Refresh table
                table.setItems(FXCollections.observableArrayList(tDA.getTransactionsByStatus("Pending")));
            }
        });
        
        // Logout
        Button btnLogout = new Button("Logout");
        btnLogout.setOnAction(e -> new LoginView(stage).show());

        VBox controls = new VBox(10, new Label("Assign to:"), cbStaff, btnAssign, btnLogout);
        root.setCenter(table);
        root.setRight(controls);
        
        stage.setScene(new Scene(root, 800, 600));
        stage.setTitle("Receptionist Dashboard");
    }

    private TableColumn<Transaction, String> col(String title, String prop) {
        TableColumn<Transaction, String> col = new TableColumn<>(title);
        col.setCellValueFactory(new PropertyValueFactory<>(prop));
        return col;
    }
    
    private void showAlert(String title, String content) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(title); a.setContentText(content); a.show();
    }
}