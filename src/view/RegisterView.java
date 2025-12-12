package view;

import controller.UserController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class RegisterView extends MainView {
    private UserController uc = new UserController();

    public RegisterView(Stage stage) { super(stage); }

    @Override
    public void show() {
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10); grid.setVgap(10);
        grid.setPadding(new Insets(25));

        Label lblTitle = new Label("Register Customer");
        lblTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        TextField txtName = new TextField(); 
        TextField txtEmail = new TextField(); txtEmail.setPromptText("must end with @email.com");
        PasswordField txtPass = new PasswordField();
        PasswordField txtConfPass = new PasswordField();
        
        // Gender Radio Buttons
        ToggleGroup tg = new ToggleGroup();
        RadioButton rbMale = new RadioButton("Male"); rbMale.setToggleGroup(tg);
        RadioButton rbFemale = new RadioButton("Female"); rbFemale.setToggleGroup(tg);
        HBox hbGender = new HBox(10, rbMale, rbFemale);

        DatePicker dpDob = new DatePicker();
        
        Button btnReg = new Button("Register");
        Button btnBack = new Button("Back to Login");
        Label lblError = new Label(); lblError.setStyle("-fx-text-fill: red;");

        // Action Register
        btnReg.setOnAction(e -> {
            String gender = rbMale.isSelected() ? "Male" : (rbFemale.isSelected() ? "Female" : null);
            
            // Panggil Controller
            String result = uc.validateRegister(
                txtName.getText(), txtEmail.getText(), txtPass.getText(), 
                txtConfPass.getText(), gender, dpDob.getValue()
            );

            if(result.equals("Success")) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setContentText("Registration Successful! Please Login.");
                alert.showAndWait();
                new LoginView(stage).show();
            } else {
                lblError.setText(result);
            }
        });

        btnBack.setOnAction(e -> new LoginView(stage).show());

        // Layout
        grid.add(lblTitle, 0, 0, 2, 1);
        grid.add(new Label("Username:"), 0, 1); grid.add(txtName, 1, 1);
        grid.add(new Label("Email:"), 0, 2); grid.add(txtEmail, 1, 2);
        grid.add(new Label("Password:"), 0, 3); grid.add(txtPass, 1, 3);
        grid.add(new Label("Confirm Pass:"), 0, 4); grid.add(txtConfPass, 1, 4);
        grid.add(new Label("Gender:"), 0, 5); grid.add(hbGender, 1, 5);
        grid.add(new Label("Date of Birth:"), 0, 6); grid.add(dpDob, 1, 6);
        grid.add(btnReg, 0, 7); grid.add(btnBack, 1, 7);
        grid.add(lblError, 0, 8, 2, 1);

        stage.setScene(new Scene(grid, 500, 550));
        stage.setTitle("GoVlash - Register");
    }
}