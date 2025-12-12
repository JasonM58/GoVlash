package view;

import controller.UserController;
import dataaccess.ServiceDA;
import dataaccess.TransactionDA;
import model.Service;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CustomerView extends MainView {
    private TransactionDA tDA = new TransactionDA();

    public CustomerView(Stage stage) { super(stage); }

    @Override
    public void show() {
        BorderPane root = new BorderPane();
        
        TableView<Service> table = new TableView<>();
        TableColumn<Service, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("serviceName"));
        table.getColumns().add(nameCol);
        
        ServiceDA serviceDA = new ServiceDA();
        table.setItems(FXCollections.observableArrayList(serviceDA.getAllServices()));

        // Form Order
        TextField txtWeight = new TextField(); txtWeight.setPromptText("Weight (Kg)");
        TextArea txtNotes = new TextArea(); txtNotes.setPromptText("Notes");
        txtNotes.setMaxHeight(100);
        Button btnOrder = new Button("Place Order");
        Label lblError = new Label(); lblError.setStyle("-fx-text-fill: red;");

        btnOrder.setOnAction(e -> {
            Service selected = table.getSelectionModel().getSelectedItem();
            String weightStr = txtWeight.getText();
            
            if(selected == null) {
                lblError.setText("Select a service"); return;
            }
            
            try {
                double weight = Double.parseDouble(weightStr);
                if(weight < 2 || weight > 50) {
                    lblError.setText("Weight must be between 2 - 50 Kg"); return;
                }
                if(txtNotes.getText().length() > 250) {
                    lblError.setText("Notes too long"); return;
                }
                
                tDA.insertTransaction(selected.getServiceID(), UserController.currentUser.getUserID(), weight, txtNotes.getText());
                Alert a = new Alert(Alert.AlertType.INFORMATION);
                a.setContentText("Order Placed Successfully!");
                a.show();
                
            } catch (NumberFormatException ex) {
                lblError.setText("Weight must be number");
            }
        });

        VBox right = new VBox(10, new Label("Order Details"), txtWeight, txtNotes, lblError, btnOrder, new Button("Logout"));
        right.setPadding(new Insets(10));
        
        ((Button)right.getChildren().get(5)).setOnAction(e -> new LoginView(stage).show());

        root.setCenter(table);
        root.setRight(right);
        stage.setScene(new Scene(root, 700, 500));
        stage.setTitle("Customer Dashboard");
    }
}