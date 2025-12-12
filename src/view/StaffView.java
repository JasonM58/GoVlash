package view;

import controller.UserController;
import dataaccess.TransactionDA;
import model.Transaction;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class StaffView extends MainView {
    private TransactionDA tDA = new TransactionDA();

    public StaffView(Stage stage) { super(stage); }

    @Override
    public void show() {
        BorderPane root = new BorderPane();
        
        // Table Assigned Orders
        TableView<Transaction> table = new TableView<>();
        table.getColumns().add(createCol("ID", "transactionID"));
        table.getColumns().add(createCol("Customer", "customerName"));
        table.getColumns().add(createCol("Service", "serviceName"));
        table.getColumns().add(createCol("Status", "transactionStatus"));

        // Load data khusus untuk Staff yang sedang login
        int staffID = UserController.currentUser.getUserID();
        table.setItems(FXCollections.observableArrayList(tDA.getAssignedOrders(staffID)));
        table.setPlaceholder(new Label("No assigned jobs yet."));

        Button btnFinish = new Button("Mark as Finished");
        Button btnLogout = new Button("Logout");

        // Action Finish
        btnFinish.setOnAction(e -> {
            Transaction selected = table.getSelectionModel().getSelectedItem();
            if(selected == null) {
                Alert a = new Alert(Alert.AlertType.ERROR);
                a.setContentText("Please select a transaction first.");
                a.show();
                return;
            }
            
            // Update Database
            tDA.markAsFinished(selected.getTransactionID());
            
            // Refresh Table
            table.setItems(FXCollections.observableArrayList(tDA.getAssignedOrders(staffID)));
            
            Alert a = new Alert(Alert.AlertType.INFORMATION);
            a.setContentText("Job Finished!");
            a.show();
        });

        btnLogout.setOnAction(e -> new LoginView(stage).show());

        VBox right = new VBox(10, new Label("Actions"), btnFinish, btnLogout);
        right.setPadding(new Insets(10));
        
        root.setCenter(table);
        root.setRight(right);

        stage.setScene(new Scene(root, 800, 500));
        stage.setTitle("Laundry Staff Dashboard");
    }

    private TableColumn<Transaction, String> createCol(String title, String prop) {
        TableColumn<Transaction, String> col = new TableColumn<>(title);
        col.setCellValueFactory(new PropertyValueFactory<>(prop));
        return col;
    }
}