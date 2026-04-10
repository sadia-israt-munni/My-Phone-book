package myphonebook;

import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class ViewContactController {
    public VBox getView() {
        TextArea area = new TextArea(FileManager.readAll());
        area.setEditable(false);

        Button back = new Button("Back");
        back.setOnAction(e -> SceneManager.showDashboard());

        VBox box = new VBox(10, area, back);
        box.getStyleClass().add("card");
        return box;
    }
}