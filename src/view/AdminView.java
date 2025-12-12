package view;

import controller.UserController;
import dataaccess.TransactionDA;
import model.Transaction;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class AdminView extends MainView {
    private TransactionDA tDA = new TransactionDA();

    public AdminView(Stage stage) { super(stage); }

    @Override
    public void show() {
        BorderPane root = new BorderPane();
        TabPane tabPane = new TabPane();

        // --- TAB 1: ALL TRANSACTIONS ---
        Tab tabTrans = new Tab("All Transactions");
        tabTrans.setClosable(false);
        
        TableView<Transaction> table = new TableView<>();
        table.getColumns().add(createCol("ID", "transactionID"));
        table.getColumns().add(createCol("Customer", "customerName"));
        table.getColumns().add(createCol("Service", "serviceName"));
        table.getColumns().add(createCol("Status", "transactionStatus"));
        
        // Admin bisa melihat semua status (Gunakan method getTransactionsByStatus atau buat getAll di DA)
        // Disini saya pakai getTransactionsByStatus "Pending" sebagai contoh, Anda bisa buat method baru getAllTransactions di DA
        table.setItems(FXCollections.observableArrayList(tDA.getTransactionsByStatus("Finished")));
        table.setPlaceholder(new Label("No finished transactions."));
        
        tabTrans.setContent(table);

        // --- TAB 2: LOGOUT (Dummy Tab for button placement or just put button on top) ---
        // Kita taruh tombol logout di atas saja
        Button btnLogout = new Button("Logout");
        btnLogout.setOnAction(e -> new LoginView(stage).show());
        ToolBar toolBar = new ToolBar(new Label("Admin Dashboard  "), btnLogout);

        tabPane.getTabs().add(tabTrans);
        
        root.setTop(toolBar);
        root.setCenter(tabPane);

        stage.setScene(new Scene(root, 800, 600));
        stage.setTitle("Admin Dashboard");
    }

    private TableColumn<Transaction, String> createCol(String title, String prop) {
        TableColumn<Transaction, String> col = new TableColumn<>(title);
        col.setCellValueFactory(new PropertyValueFactory<>(prop));
        return col;
    }
}