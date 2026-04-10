package myphonebook;

import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class DashboardController {
    public VBox getView() {
        Button add = new Button("Add Contact");
        Button view = new Button("View Contacts");
        Button logout = new Button("Logout");

        add.setOnAction(e -> SceneManager.showAdd());
        view.setOnAction(e -> SceneManager.showView());
        logout.setOnAction(e -> SceneManager.showLogin());

        VBox box = new VBox(15, add, view, logout);
        box.getStyleClass().add("card");
        return box;
    }
}