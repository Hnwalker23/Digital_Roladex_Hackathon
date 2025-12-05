import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class MyProfilePane extends VBox {

    public MyProfilePane(Stage primaryStage) {
        // Title Label with Neon Styling
        Label title = new Label("\u2728 My Profile \u2728");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: magenta; -fx-font-family: 'Courier New';");

        // Profile Information (no card styling)
        VBox profileBox = new VBox(25); // Increased spacing for more separation
        profileBox.setPadding(new Insets(20));

        Profile myprofile = new Profile("Jane Smith","873-999-0034","jsmith@workmail.com","finance");



        // Profile labels with Neon Styling
        Label nameLabel = new Label("Name: " + myprofile.getName());
        nameLabel.setTextFill(Color.CYAN);
        Label numberLabel = new Label("Phone: " + myprofile.getNumber());
        numberLabel.setTextFill(Color.LIGHTYELLOW);
        Label emailLabel = new Label("Email: " +"\n" + myprofile.getEmail());
        emailLabel.setTextFill(Color.LIGHTGREEN);
        Label industryLabel = new Label("Industry: "+ "\n" + myprofile.getIndustry());
        industryLabel.setTextFill(Color.ORANGE);

        // Set consistent font for labels
        nameLabel.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 30");
        numberLabel.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 30");
        emailLabel.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 30");
        industryLabel.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 30");

        // Add labels to profile box
        profileBox.getChildren().addAll(nameLabel, numberLabel, emailLabel, industryLabel);

        // Add the profileBox directly to the main layout (no ScrollPane, no black background)
        this.getChildren().addAll(title, profileBox);

        // Back Button (navigates to the previous pane)
        Button backButton = new Button("\u25C0 Back");
        backButton.setStyle("-fx-background-color: magenta; -fx-text-fill: black; -fx-font-family: 'Courier New'; -fx-font-weight: bold;");
        backButton.setOnAction(e -> primaryStage.setScene(InitialPane.createInitialScene(primaryStage)));

        // Add the back button to the layout
        this.getChildren().add(backButton);

        // Set layout properties
        this.setAlignment(Pos.TOP_CENTER);
        this.setSpacing(30); // Increased the space between the elements
        this.setPadding(new Insets(20));
        this.setStyle("-fx-background-color: darkblue;");
    }
}