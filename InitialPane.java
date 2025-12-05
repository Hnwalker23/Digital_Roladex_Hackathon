import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;

public class InitialPane extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setScene(createInitialScene(primaryStage));
        primaryStage.setTitle("Main Menu");
        primaryStage.show();
    }

    public static Scene createInitialScene(Stage primaryStage) {
        // Title label with retro 80s font styling
        Label titleLabel = new Label("Digi-Dex");
        titleLabel.setTextFill(Color.WHITE);
        titleLabel.setPadding(new Insets(0,0,40.0,0));
        titleLabel.setStyle("-fx-font-size: 45px; -fx-font-weight: bold; -fx-font-family: 'Courier New'; -fx-padding: 20px; -fx-effect: dropshadow(gaussian, rgba(255, 0, 255, 0.7), 10, 0.5, 2, 2);");

        // Buttons with retro 80s vibe, neon colors and shadow effects
        Button button1 = new Button("New Contact");
        Button button2 = new Button("Acsess Digi-Dex");
        Button button3 = new Button("My Profile");

        // Apply neon-style button styles
        button1.setStyle("-fx-background-color: #ff00ff; -fx-text-fill: white; -fx-font-size: 18px; -fx-padding: 15px; -fx-effect: dropshadow(gaussian, rgba(255, 255, 255, 0.5), 10, 0.7, 3, 3);");
        button2.setStyle("-fx-background-color: #00ffff; -fx-text-fill: white; -fx-font-size: 18px; -fx-padding: 15px; -fx-effect: dropshadow(gaussian, rgba(255, 255, 255, 0.5), 10, 0.7, 3, 3);");
        button3.setStyle("-fx-background-color: #ff6600; -fx-text-fill: white; -fx-font-size: 18px; -fx-padding: 15px; -fx-effect: dropshadow(gaussian, rgba(255, 255, 255, 0.5), 10, 0.7, 3, 3);");

        // Set up button actions to navigate to respective pages
        button1.setOnAction(e -> primaryStage.setScene(new Scene(new NewPane(primaryStage), 500, 600)));
        button2.setOnAction(e -> primaryStage.setScene(new Scene(new ExistingPane(primaryStage), 500, 600)));
        button3.setOnAction(e -> primaryStage.setScene(new Scene(new MyProfilePane(primaryStage), 500, 600)));

        // VBox layout to hold title and buttons
        VBox vbox = new VBox(30, titleLabel, button1, button2, button3);
        vbox.setStyle("-fx-background-color: #001f3d; -fx-padding: 40px; -fx-alignment: center;");

        // Center the content and give equal width to the buttons
        vbox.setAlignment(Pos.CENTER);
        button1.setMaxWidth(Double.MAX_VALUE);
        button2.setMaxWidth(Double.MAX_VALUE);
        button3.setMaxWidth(Double.MAX_VALUE);

        // Create and return the scene
        return new Scene(vbox, 500, 600);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
