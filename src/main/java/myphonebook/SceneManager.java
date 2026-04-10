package myphonebook;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneManager {
    private static Stage stage;

    public static void setStage(Stage s) {
        stage = s;
    }

    private static Scene applyCSS(Scene scene) {
        scene.getStylesheets().add(SceneManager.class.getResource("style.css").toExternalForm());
        return scene;
    }

    public static void showLogin() {
        stage.setScene(applyCSS(new Scene(new LoginController().getView(), 400, 280)));
        stage.setTitle("My Phone Book - Login");
        stage.show();
    }

    public static void showDashboard() {
        stage.setScene(applyCSS(new Scene(new DashboardController().getView(), 400, 300)));
        stage.setTitle("My Phone Book - Dashboard");
    }

    public static void showAdd() {
        stage.setScene(applyCSS(new Scene(new AddContactController().getView(), 400, 320)));
        stage.setTitle("My Phone Book - Add Contact");
    }

    public static void showView() {
        stage.setScene(applyCSS(new Scene(new ViewContactController().getView(), 420, 400)));
        stage.setTitle("My Phone Book - View Contacts");
    }
}