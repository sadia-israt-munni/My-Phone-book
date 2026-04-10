package myphonebook;

import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class LoginController {
    public VBox getView() {
        Label titleLabel = new Label("My Phone Book");
        titleLabel.getStyleClass().add("login-title");

        TextField user = new TextField();
        user.setPromptText("Username");

        PasswordField pass = new PasswordField();
        pass.setPromptText("Password");

        Button loginBtn = new Button("Login");
        Label msg = new Label();

        loginBtn.setOnAction(e -> {
            if (AuthService.login(user.getText().trim(), pass.getText().trim())) {
                SceneManager.showDashboard();
            } else {
                msg.setText("Invalid login!");
            }
        });

        VBox box = new VBox(15, titleLabel, user, pass, loginBtn, msg);
        box.getStyleClass().add("card");
        return box;
    }
}