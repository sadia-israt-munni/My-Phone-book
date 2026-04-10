package myphonebook;

import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class AddContactController {
    public VBox getView() {
        TextField name = new TextField(); name.setPromptText("Name");
        TextField phone = new TextField(); phone.setPromptText("Phone");

        Button save = new Button("Save");
        Button back = new Button("Back");
        Label msg = new Label();

        save.setOnAction(e -> {
            if (name.getText().trim().isEmpty() || phone.getText().trim().isEmpty()) {
                msg.setText("Name and Phone required!");
                return;
            }
            Contact c = new Contact(name.getText().trim(), phone.getText().trim());
            FileManager.save(c);
            msg.setText("Contact Saved!");
        });

        back.setOnAction(e -> SceneManager.showDashboard());

        VBox box = new VBox(10, name, phone, save, back, msg);
        box.getStyleClass().add("card");
        return box;
    }
}