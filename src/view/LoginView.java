package view;

import controller.UserController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginView extends MainView {
    private UserController uc = new UserController();

    public LoginView(Stage stage) { super(stage); }

    @Override
    public void show() {
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setVgap(10); grid.setHgap(10);

        TextField txtEmail = new TextField(); txtEmail.setPromptText("Email");
        PasswordField txtPass = new PasswordField(); txtPass.setPromptText("Password");
        Label lblError = new Label(); lblError.setStyle("-fx-text-fill: red;");
        
        Button btnLogin = new Button("Login");
        Button btnReg = new Button("Register");

        btnLogin.setOnAction(e -> {
            if (uc.login(txtEmail.getText(), txtPass.getText())) {
                String role = UserController.currentUser.getUserRole();
                if(role.equals("Receptionist")) new ReceptionistView(stage).show();
                else if(role.equals("Laundry Staff")) new StaffView(stage).show();
                else if(role.equals("Customer")) new CustomerView(stage).show();
                else new AdminView(stage).show(); // Admin
            } else {
                lblError.setText("Invalid Credentials");
            }
        });
        
        btnReg.setOnAction(e -> new RegisterView(stage).show());

        grid.add(new Label("GoVlash Login"), 0, 0, 2, 1);
        grid.add(new Label("Email:"), 0, 1); grid.add(txtEmail, 1, 1);
        grid.add(new Label("Password:"), 0, 2); grid.add(txtPass, 1, 2);
        grid.add(btnLogin, 0, 3); grid.add(btnReg, 1, 3);
        grid.add(lblError, 0, 4, 2, 1);

        stage.setScene(new Scene(grid, 400, 300));
        stage.show();
    }
}